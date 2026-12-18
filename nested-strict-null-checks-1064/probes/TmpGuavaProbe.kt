package tools.jackson.module.kotlin.guavaprobe

import com.google.common.collect.ImmutableList
import com.google.common.collect.ImmutableMap
import com.google.common.collect.ImmutableSet
import tools.jackson.databind.DatabindException
import tools.jackson.databind.ObjectMapper
import tools.jackson.datatype.guava.GuavaModule
import tools.jackson.module.kotlin.KotlinFeature
import tools.jackson.module.kotlin.jacksonTypeRef
import tools.jackson.module.kotlin.jsonMapper
import tools.jackson.module.kotlin.kotlinModule
import java.io.File
import kotlin.test.Test

data class G1(val v: ImmutableList<List<Int>>)
data class G2(val v: List<ImmutableList<Int>>)
data class G3(val v: ImmutableList<ImmutableList<Int>>)
data class G4(val v: ImmutableMap<String, List<Int>>)
data class G6(val v: List<ImmutableSet<Int>>)
data class G7(val v: ImmutableList<List<Int?>>)
data class G9(val v: List<List<ImmutableList<Int>>>)
data class G10(val v: ImmutableList<Int>)
data class G11(val v: List<ImmutableList<List<Int?>>>)
data class G12(val v: List<ImmutableList<List<Int>>>)
data class G13(val v: Map<String, ImmutableList<List<Int?>>>)
data class G14(val v: List<ImmutableMap<String, List<Int?>>>)
data class G15(val v: List<List<ImmutableList<List<Int?>>>>)
data class G16(val v: List<ImmutableList<ImmutableList<List<Int?>>>>)
data class G17(val v: List<ImmutableList<List<List<Int>>>>)

class TmpGuavaProbe {
    private val out = StringBuilder()
    private val renderer: ObjectMapper = jsonMapper { addModule(kotlinModule()); addModule(GuavaModule()) }
    private val mappers = linkedMapOf(
        "guava" to jsonMapper { addModule(kotlinModule()); addModule(GuavaModule()) },
        "guavaFirst" to jsonMapper { addModule(GuavaModule()); addModule(kotlinModule()) },
        "guava/off" to jsonMapper { addModule(kotlinModule { disable(KotlinFeature.StrictNullChecks) }); addModule(GuavaModule()) },
    )

    private inline fun <reified T> case(name: String, vararg inputs: String) {
        val ref = jacksonTypeRef<T>()
        for ((mapperName, mapper) in mappers) {
            for (json in inputs) {
                val result = try {
                    renderer.writeValueAsString(mapper.readValue(json, ref))
                } catch (e: Throwable) {
                    "!" + e.javaClass.simpleName + ((e as? DatabindException)?.pathReference?.let { " @ $it" } ?: "")
                }
                out.append(mapperName).append(" | ").append(name).append(" | ").append(json).append(" | - => ").append(result).append('\n')
            }
        }
    }

    @Test
    fun run() {
        val l2 = arrayOf("""{"v":[[1]]}""", """{"v":[null]}""", """{"v":[[null]]}""")
        val ml = arrayOf("""{"v":{"a":[1]}}""", """{"v":{"a":null}}""", """{"v":{"a":[null]}}""")
        case<G1>("G1 ImmutableList<List<Int>>", *l2)
        case<G2>("G2 List<ImmutableList<Int>>", *l2)
        case<G3>("G3 ImmutableList<ImmutableList<Int>>", *l2)
        case<G4>("G4 ImmutableMap<String,List<Int>>", *ml)
        case<G6>("G6 List<ImmutableSet<Int>>", *l2)
        case<G7>("G7 ImmutableList<List<Int?>>", *l2)
        case<G9>("G9 List<List<ImmutableList<Int>>>", """{"v":[[[1]]]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")
        case<G10>("G10 ImmutableList<Int>", """{"v":[1]}""", """{"v":[null]}""")
        val l3 = arrayOf("""{"v":[[[1]]]}""", """{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")
        case<G11>("G11 List<ImmutableList<List<Int?>>>", *l3)
        case<G12>("G12 List<ImmutableList<List<Int>>>", *l3)
        case<G13>("G13 Map<String,ImmutableList<List<Int?>>>", """{"v":{"a":[[1]]}}""", """{"v":{"a":null}}""", """{"v":{"a":[null]}}""", """{"v":{"a":[[null]]}}""")
        case<G14>("G14 List<ImmutableMap<String,List<Int?>>>", """{"v":[{"a":[1]}]}""", """{"v":[null]}""", """{"v":[{"a":null}]}""", """{"v":[{"a":[null]}]}""")
        case<G15>("G15 List<List<ImmutableList<List<Int?>>>>", """{"v":[[[[1]]]]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")
        case<G16>("G16 List<ImmutableList<ImmutableList<List<Int?>>>>", """{"v":[[[[1]]]]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")
        case<G17>("G17 List<ImmutableList<List<List<Int>>>>", """{"v":[[[[1]]]]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")

        val file = File(System.getProperty("probe.out"))
        file.parentFile?.mkdirs()
        file.writeText(out.toString())
        println("GUAVAPROBE lines=" + out.lines().size)
    }
}
