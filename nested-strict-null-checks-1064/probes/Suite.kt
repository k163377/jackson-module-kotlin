fun main(args:Array<String>) {
    val prefix = args[0]
    fun run(name: String, task: () -> Unit) {
        System.setProperty("probe.out", "$prefix/$name.out")
        task()
    }
    run("fuzz") { tools.jackson.module.kotlin.fuzz.TmpFuzzProbe().run() }
    run("diff") { tools.jackson.module.kotlin.probe.TmpDiffProbe().run() }
    run("adv") { tools.jackson.module.kotlin.probe2.TmpAdvProbe().run() }
    run("state") { tools.jackson.module.kotlin.probe3.TmpStateProbe().run() }
    run("guava") { tools.jackson.module.kotlin.guavaprobe.TmpGuavaProbe().run() }
}
