# StrictNullChecks の JMH 比較

[モデル](src/main/kotlin/bench/Models.kt) と [通常のコンテナ](src/main/java/bench/Deser.java)・[contextualize しないコンテナ](src/main/java/bench/NonContextualizing.java) をまとめた。通常のコンテナでは標準設定と `StrictOff` を比較し、モジュールの jar を無改造版と試作で差し替える。**ビルドと13ベンチマークの一覧表示まで確認済み。性能は未計測。**

1. [再開手順](../REPLAY.md) に従い、同じ基点で無改造と試作の2つを用意し、それぞれ `./mvnw -nsu package -DskipTests` で jar を作る。同じ JDK・Kotlin・databind を使う。
2. このディレクトリに移動し、計測対象のモジュール jar を `libs/baseline/jackson-module-kotlin.jar` と `libs/prototype/jackson-module-kotlin.jar` に置く。`pom.xml` のコンパイル用依存は後者を参照する。元の試作は Kotlin 2.2.21 で、比較する jar が 2.3.21 なら `-Dkotlin.version=2.3.21` を加える。
3. PowerShell 7 で以下を実行すると、計測を行わずに対象一覧を確認できる。Maven を PATH に入れるか、リポジトリの wrapper を使用する。

```powershell
mvn -nsu clean compile org.apache.maven.plugins:maven-dependency-plugin:3.9.0:build-classpath '-DincludeScope=runtime' '-Dmdep.outputFile=target/cp.txt'
$deps = (Get-Content target/cp.txt -Raw).Trim()
$variant = 'baseline'
$cp = @('target/classes', $deps, "libs/$variant/jackson-module-kotlin.jar") -join [IO.Path]::PathSeparator
java -cp $cp org.openjdk.jmh.Main -l
```

実測する際は `$variant` を切り替えるたびに `$cp` も組み直す。`-DincludeScope=runtime` はコンパイル用の system 依存を除き、比較対象の jar だけを実行時に読み込むための指定。`$deps` にモジュール本体が含まれていないことを確認する。

```powershell
java -cp $cp org.openjdk.jmh.Main 'bench.*' -bm thrpt -wf 2 -wbs 3 -wi 3 -w 1s -f 2 -bs 3 -i 2 -r 1500ms -rf csv -rff "target/$variant-thrpt.csv"
java -cp $cp org.openjdk.jmh.Main 'bench.*' -bm ss -tu ms -gc true -f 10 -rf csv -rff "target/$variant-ss.csv"
```

throughput と初回デシリアライザ構築を含む single-shot は分けて評価する。比較中は依存物を固定し、計測条件と結果を両方残す。
