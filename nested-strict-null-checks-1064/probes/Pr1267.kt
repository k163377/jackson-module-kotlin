import com.fasterxml.jackson.annotation.JsonSetter
import com.fasterxml.jackson.annotation.Nulls
import tools.jackson.core.JsonParser
import tools.jackson.databind.BeanDescription
import tools.jackson.databind.deser.jdk.CollectionDeserializer
import tools.jackson.databind.deser.std.StdDeserializer
import tools.jackson.databind.deser.ValueDeserializerModifier
import tools.jackson.databind.DeserializationConfig
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.json.JsonMapper
import tools.jackson.databind.module.SimpleModule
import tools.jackson.databind.type.CollectionType
import tools.jackson.databind.ValueDeserializer
import tools.jackson.module.kotlin.jacksonMapperBuilder
import tools.jackson.module.kotlin.kotlinModule
import tools.jackson.module.kotlin.readValue

fun main() {
    MixedNulls().probe()
    CustomContainers().probe()
}

private class MixedNulls {
    data class LMNullable(val v: List<Map<String, Any?>>)
    data class MLMNullable(val v: Map<String, List<Map<String, Any?>>>)
    data class LMNonNull(val v: List<Map<String, Any>>)
    data class LLNullable(val v: List<List<Int?>>)
    data class LLNonNull(val v: List<List<Int>>)
    data class LNullableL(val v: List<List<Int>?>)
    data class AANullable(val v: Array<Array<Int?>>)
    data class AANonNull(val v: Array<Array<Int>>)
    data class LLLNonNull(val v: List<List<List<Int>>>)
    data class LLLInnerNullable(val v: List<List<List<Int?>>>)
    data class LNullableLL(val v: List<List<List<Int>>?>)
    data class LLNullableL(val v: List<List<List<Int>?>>)
    data class ExplicitFailLLNullable(@param:JsonSetter(contentNulls = Nulls.FAIL) val v: List<List<Int?>>)
    data class ArrProp(val v: Array<String>)
    data class ListProp(val v: List<String>)
    data class ListOfArrProp(val v: List<Array<String>>)

    private val mapper = jacksonMapperBuilder().build()
    private val out = StringBuilder()

    private fun run(name: String, expect: String, block: () -> Any?) {
        val actual = try {
            val r = block()
            "OK " + when (r) {
                is Array<*> -> r.contentDeepToString()
                else -> r.toString()
            }
        } catch (e: Throwable) {
            "EX " + e.javaClass.simpleName + ": " + (e.message ?: "").lineSequence().first().take(100)
        }
        val mark = if (actual.startsWith(expect)) "  " else "!!"
        out.append("$mark $name | expect=$expect | $actual\n")
    }

    private fun arrDeser() = object : ValueDeserializer<Array<String>>() {
        override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Array<String> {
            p.skipChildren()
            return arrayOf("custom")
        }
    }

    private fun arrDeserTyped() = object : StdDeserializer<Array<String>>(Array<String>::class.java) {
        override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Array<String> {
            p.skipChildren()
            return arrayOf("custom")
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun listDeser() = object : ValueDeserializer<List<*>>() {
        override fun deserialize(p: JsonParser, ctxt: DeserializationContext): List<*> {
            p.skipChildren()
            return listOf("custom")
        }
    }

    fun probe() {
        run("L<M<S,Any?>> [{t:null}]", "OK") { mapper.readValue<LMNullable>("""{"v":[{"t":null}]}""") }
        run("L<M<S,Any?>> [null]", "EX") { mapper.readValue<LMNullable>("""{"v":[null]}""") }
        run("M<S,L<M<S,Any?>>> {s:[{t:null}]}", "OK") { mapper.readValue<MLMNullable>("""{"v":{"s":[{"t":null}]}}""") }
        run("L<M<S,Any>> [{t:null}]", "EX") { mapper.readValue<LMNonNull>("""{"v":[{"t":null}]}""") }
        run("L<L<Int?>> [[null]]", "OK") { mapper.readValue<LLNullable>("""{"v":[[null]]}""") }
        run("L<L<Int>> [[null]]", "EX") { mapper.readValue<LLNonNull>("""{"v":[[null]]}""") }
        run("L<L<Int>> [null]", "EX") { mapper.readValue<LLNonNull>("""{"v":[null]}""") }
        run("L<L<Int>?> [null]", "OK") { mapper.readValue<LNullableL>("""{"v":[null]}""") }
        run("L<L<Int>?> [[null]]", "EX") { mapper.readValue<LNullableL>("""{"v":[[null]]}""") }
        run("A<A<Int?>> [[null]]", "OK") { mapper.readValue<AANullable>("""{"v":[[null]]}""").v.contentDeepToString() }
        run("A<A<Int>> [[null]]", "EX") { mapper.readValue<AANonNull>("""{"v":[[null]]}""").v.contentDeepToString() }
        run("L<L<L<Int>>> [[[null]]]", "EX") { mapper.readValue<LLLNonNull>("""{"v":[[[null]]]}""") }
        run("L<L<L<Int>>> [[null]]", "EX") { mapper.readValue<LLLNonNull>("""{"v":[[null]]}""") }
        run("L<L<L<Int?>>> [[[null]]]", "OK") { mapper.readValue<LLLInnerNullable>("""{"v":[[[null]]]}""") }
        run("L<L<L<Int>>?> [null]", "OK") { mapper.readValue<LNullableLL>("""{"v":[null]}""") }
        run("L<L<L<Int>>?> [[null]]", "EX") { mapper.readValue<LNullableLL>("""{"v":[[null]]}""") }
        run("L<L<L<Int>>?> [[[null]]]", "EX") { mapper.readValue<LNullableLL>("""{"v":[[[null]]]}""") }
        run("L<L<L<Int>?>> [null]", "EX") { mapper.readValue<LLNullableL>("""{"v":[null]}""") }
        run("L<L<L<Int>?>> [[null]]", "OK") { mapper.readValue<LLNullableL>("""{"v":[[null]]}""") }
        run("L<L<L<Int>?>> [[[null]]]", "EX") { mapper.readValue<LLNullableL>("""{"v":[[[null]]]}""") }
        run("@FAIL L<L<Int?>> [null]", "EX") { mapper.readValue<ExplicitFailLLNullable>("""{"v":[null]}""") }
        run("@FAIL L<L<Int?>> [[null]]", "OK") { mapper.readValue<ExplicitFailLLNullable>("""{"v":[[null]]}""") }

        val arrMapper = jacksonMapperBuilder()
            .addModule(SimpleModule().addDeserializer(Array<String>::class.java, arrDeser()))
            .build()
        run("custom Array<String> (handledType=null) root", "OK [custom]") { arrMapper.readValue<Array<String>>("""["original"]""") }
        run("custom Array<String> (handledType=null) prop", "OK") { arrMapper.readValue<ArrProp>("""{"v":["original"]}""").v.contentToString() }
        run("custom Array<String> (handledType=null) in List", "OK") {
            arrMapper.readValue<ListOfArrProp>("""{"v":[["original"]]}""").v.map { it.contentToString() }
        }

        val arrTypedMapper = jacksonMapperBuilder()
            .addModule(SimpleModule().addDeserializer(Array<String>::class.java, arrDeserTyped()))
            .build()
        run("custom Array<String> (StdDeserializer) root", "OK [custom]") { arrTypedMapper.readValue<Array<String>>("""["original"]""") }
        run("custom Array<String> (StdDeserializer) prop", "OK") { arrTypedMapper.readValue<ArrProp>("""{"v":["original"]}""").v.contentToString() }

        @Suppress("UNCHECKED_CAST")
        val listMapper = jacksonMapperBuilder()
            .addModule(SimpleModule().addDeserializer(List::class.java as Class<List<*>>, listDeser()))
            .build()
        run("custom List (handledType=null) root", "OK [custom]") { listMapper.readValue<List<String>>("""["original"]""") }
        run("custom List (handledType=null) prop", "OK") { listMapper.readValue<ListProp>("""{"v":["original"]}""") }

        print(out)
    }
}

private class CustomContainers {
    private val out = StringBuilder()

    private fun run(name: String, block: () -> Any?) {
        val actual = try {
            "OK " + block().toString()
        } catch (e: Throwable) {
            "EX " + e.javaClass.simpleName + ": " + (e.message ?: "").lineSequence().first().take(100)
        }
        out.append("$name | $actual\n")
    }

    object Marker : ValueDeserializer<List<*>>() {
        override fun deserialize(p: JsonParser, ctxt: DeserializationContext): List<*> {
            p.skipChildren()
            return listOf("replaced")
        }
    }

    private fun replacingModule() = SimpleModule().setDeserializerModifier(object : ValueDeserializerModifier() {
        override fun modifyCollectionDeserializer(
            config: DeserializationConfig,
            type: CollectionType,
            beanDescRef: BeanDescription.Supplier,
            deserializer: ValueDeserializer<*>,
        ): ValueDeserializer<*> = if (deserializer is CollectionDeserializer) Marker else deserializer
    })

    fun probe() {
        val skipMapper = jacksonMapperBuilder().changeDefaultNullHandling { it.withContentNulls(Nulls.SKIP) }.build()
        run("SKIP default, Map<String, Any?> nested untyped") {
            skipMapper.readValue<Map<String, Any?>>("""{"a":{"b":null},"c":[null],"d":null}""")
        }
        run("SKIP default, Any root") { skipMapper.readValue<Any>("""{"a":{"b":null},"c":[null]}""") }
        val plain = jacksonMapperBuilder().build()
        run("plain, Any root nested") { plain.readValue<Any>("""{"a":{"b":null},"c":[[1,null]]}""") }

        val kotlinFirst = JsonMapper.builder().addModule(kotlinModule()).addModule(replacingModule()).build()
        val kotlinLast = JsonMapper.builder().addModule(replacingModule()).addModule(kotlinModule()).build()
        run("modifier replaces CollectionDeserializer, kotlin first") { kotlinFirst.readValue<List<Int>>("""[1]""") }
        run("modifier replaces CollectionDeserializer, kotlin last") { kotlinLast.readValue<List<Int>>("""[1]""") }

        print(out)
    }
}
