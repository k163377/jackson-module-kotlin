import tools.jackson.databind.exc.InvalidNullException
import tools.jackson.module.kotlin.jacksonMapperBuilder
import tools.jackson.module.kotlin.readValue

private data class BothRequired(val v: List<List<Int>>)
private data class NullableElement(val v: List<List<Int?>>)
private data class NullableList(val v: List<List<Int>?>)
private data class BothNullable(val v: List<List<Int?>?>)

// Probe each position separately. Let unexpected exceptions fail the run.
fun main() {
    val mapper = jacksonMapperBuilder().build()
    fun row(type: String, read: (String) -> Any) {
        val cells = listOf("[null]", "[[null]]").map { value ->
            try {
                read("""{"v":$value}""").toString()
            } catch (_: InvalidNullException) {
                "InvalidNullException"
            }
        }
        println("$type\t" + cells.joinToString("\t"))
    }

    println("type\t[null]\t[[null]]")
    row("List<List<Int>>") { mapper.readValue<BothRequired>(it).v }
    row("List<List<Int?>>") { mapper.readValue<NullableElement>(it).v }
    row("List<List<Int>?>") { mapper.readValue<NullableList>(it).v }
    row("List<List<Int?>?>") { mapper.readValue<BothNullable>(it).v }
}
