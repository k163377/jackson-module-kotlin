# PowerShell 7. Run from the jackson-module-kotlin checkout.
# Builds only inside a fresh target subdirectory. No checkout or index changes.
[CmdletBinding()]
param(
    [ValidateSet('base','claude','refine','after','copy','standard','build','md','scope','bind','pr1267','first','rewrite','explicit','previous','post')]
    [string]$Variant='base',
    [ValidateSet('Paths','Matrix','Edge','Extra','Convert','Deep','Conv','Fuzz','All','Real','Levels','Pr1267')]
    [string]$Probe='Paths',
    [string]$M2=(Join-Path $HOME '.m2/repository'),
    [string]$GuavaJar,
    [string]$DatabindJar
)
$ErrorActionPreference='Stop'
$root=git rev-parse --show-toplevel
if ($LASTEXITCODE -ne 0 -or !$root) { throw 'Run from the Git checkout' }
$relative='target/nested-replay-'+[guid]::NewGuid().ToString('N').Substring(0,10)
$out=Join-Path $root $relative
$old=Test-Path -LiteralPath "$PSScriptRoot/earlier/$Variant.patch"
$ref=if ($old) {'83b400a0'} else {'6d01b195'}
$section=if ($old) {'earlier'} else {'main'}
$jdk=Join-Path $env:JAVA_HOME 'bin'
$sep=[IO.Path]::PathSeparator
$cp=@()
$compiler=@()
$extra=@()
foreach ($row in (Import-Csv -LiteralPath "$PSScriptRoot/dependencies.tsv" -Delimiter ([char]9))) {
    if ($row.group -eq 'guava' -and $Probe -notin @('All','Real')) { continue }
    $jar=Join-Path $M2 $row.path
    if ($GuavaJar -and $row.path -match 'jackson-datatype-guava') { $jar=$GuavaJar }
    if ($DatabindJar -and $row.path -match '/jackson-databind/') { $jar=$DatabindJar }
    if (!(Test-Path -LiteralPath $jar)) { throw "Missing jar: $jar" }
    if ((Get-FileHash -LiteralPath $jar).Hash -ne $row.sha256) { Write-Warning "Different jar: $jar" }
    $jar=(Resolve-Path -LiteralPath $jar).Path
    switch ($row.group) {
        'compiler' {$compiler+=$jar}
        'guava' {$extra+=$jar}
        'runtime' {$cp+=$jar}
    }
}
function Invoke-ProbeKotlinCompiler([string]$dest, [string]$classpath, [string[]]$sources) {
    & "$jdk/java" -cp (($compiler+$cp) -join $sep) org.jetbrains.kotlin.cli.jvm.K2JVMCompiler -nowarn -no-stdlib -no-reflect -jvm-target 17 -module-name jackson-module-kotlin -classpath $classpath -d $dest @sources
    if ($LASTEXITCODE -ne 0) { throw "Kotlin compilation failed for $dest" }
}
Push-Location $root
try {
    [void][IO.Directory]::CreateDirectory($out)
    Write-Host "Replay build: $out"
    git -c core.autocrlf=false archive --format=zip --output="$out/source.zip" $ref -- src/main/kotlin src/main/java/tools
    if ($LASTEXITCODE -ne 0) { throw 'Source export failed' }
    [IO.Compression.ZipFile]::ExtractToDirectory("$out/source.zip",$out)
    if ($Variant -ne 'base') {
        git -c apply.whitespace=nowarn apply --directory="$relative" -- "$PSScriptRoot/$section/$Variant.patch"
        if ($LASTEXITCODE -ne 0) { throw 'Patch failed' }
    }
    $pkg="$out/src/main/java/tools/jackson/module/kotlin/PackageVersion.java"
    $src=[IO.File]::ReadAllText("$pkg.in").Replace('@package@','tools.jackson.module.kotlin').Replace('@projectversion@','3.4.0-SNAPSHOT').Replace('@projectgroupid@','tools.jackson.module').Replace('@projectartifactid@','jackson-module-kotlin')
    [IO.File]::WriteAllText($pkg,$src)
    $jfiles=@(Get-ChildItem "$out/src/main/java/tools" -Recurse -Filter '*.java' | ForEach-Object FullName)
    Invoke-ProbeKotlinCompiler "$out/classes" ($cp -join $sep) (@("$out/src/main/kotlin")+$jfiles)
    $rt=(@("$out/classes")+$extra+$cp) -join $sep
    & "$jdk/javac" --release 17 -encoding UTF-8 -cp $rt -d "$out/classes" @jfiles
    if ($LASTEXITCODE -ne 0) { throw 'Java compilation failed' }
    $probes="$PSScriptRoot/probes"
    if ($Probe -eq 'All') {
        $files=@(Get-ChildItem "$probes/Tmp*Probe.kt" | ForEach-Object FullName)+@("$probes/Suite.kt")
        $entry='SuiteKt'
    } elseif ($Probe -eq 'Fuzz') {
        $file="$out/Fuzz.kt"
        [IO.File]::WriteAllText($file,'fun main() { tools.jackson.module.kotlin.fuzz.TmpFuzzProbe().run() }')
        $files=@("$probes/TmpFuzzProbe.kt",$file)
        $entry='FuzzKt'
    } else {
        $files=@("$probes/$Probe.kt")
        $entry=$Probe+'Kt'
    }
    Invoke-ProbeKotlinCompiler "$out/probes.jar" $rt $files
    & "$jdk/java" "-Dprobe.out=$out/fuzz.out" -cp ("$out/probes.jar"+$sep+$rt) $entry $out | Tee-Object -FilePath "$out/$Probe.log"
    if ($LASTEXITCODE -ne 0) { throw 'Probe execution failed' }
} finally { Pop-Location }
