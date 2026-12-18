package tools.jackson.module.kotlin.probe3

import tools.jackson.core.JsonParser
import tools.jackson.core.JsonToken
import tools.jackson.core.Version
import tools.jackson.databind.BeanDescription
import tools.jackson.databind.BeanProperty
import tools.jackson.databind.DeserializationConfig
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.JacksonModule
import tools.jackson.databind.ObjectMapper
import tools.jackson.databind.ValueDeserializer
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.databind.deser.Deserializers
import tools.jackson.databind.deser.NullValueProvider
import tools.jackson.databind.deser.impl.NullsConstantProvider
import tools.jackson.databind.deser.std.StdDeserializer
import tools.jackson.databind.jsontype.TypeDeserializer
import tools.jackson.databind.type.CollectionType
import tools.jackson.module.kotlin.jsonMapper
import tools.jackson.module.kotlin.kotlinModule
import java.io.File
import java.util.LinkedList
import kotlin.test.Test

/** Stateful and not cachable: shows whether one instance is shared between values, and for how long. */
@JsonDeserialize(using = Counter.Deserializer::class)
data class Counter(val seq: Int) {
    class Deserializer : StdDeserializer<Counter>(Counter::class.java) {
        private var count = 0

        override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Counter {
            p.skipChildren()
            return Counter(++count)
        }
    }
}

/** Captures what is visible at the time it is contextualized. */
@JsonDeserialize(using = Tagged.Deserializer::class)
data class Tagged(val tag: String) {
    class Deserializer(private val tag: String = "not contextualized") : StdDeserializer<Tagged>(Tagged::class.java) {
        override fun createContextual(ctxt: DeserializationContext, property: BeanProperty?): ValueDeserializer<*> =
            Deserializer("attr=${ctxt.getAttribute("tag")} tz=${ctxt.timeZone.id} prop=${property?.name}")

        override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Tagged {
            p.skipChildren()
            return Tagged(tag)
        }
    }
}

class GuavaLikeLinkedListDeserializer(
    private val type: CollectionType,
    private val valueDeser: ValueDeserializer<*>?,
    private val nuller: NullValueProvider? = null,
) : StdDeserializer<LinkedList<*>>(type) {
    override fun createContextual(ctxt: DeserializationContext, property: BeanProperty?): ValueDeserializer<*> {
        val deser = valueDeser ?: ctxt.findContextualValueDeserializer(type.contentType, property)
        return GuavaLikeLinkedListDeserializer(type, deser, findContentNullProvider(ctxt, property, deser))
    }

    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): LinkedList<*> {
        val result = LinkedList<Any?>()
        while (p.nextToken() != JsonToken.END_ARRAY) {
            if (p.currentToken() == JsonToken.VALUE_NULL) {
                if (NullsConstantProvider.isSkipper(nuller)) continue
                result.add(nuller?.getNullValue(ctxt))
            } else {
                result.add(valueDeser!!.deserialize(p, ctxt))
            }
        }
        return result
    }
}

object GuavaLikeModule : JacksonModule() {
    override fun getModuleName(): String = "GuavaLikeModule"
    override fun version(): Version = Version.unknownVersion()
    override fun setupModule(context: SetupContext) {
        context.addDeserializers(object : Deserializers.Base() {
            override fun hasDeserializerFor(config: DeserializationConfig, valueType: Class<*>): Boolean = valueType == LinkedList::class.java

            override fun findCollectionDeserializer(
                type: CollectionType,
                config: DeserializationConfig,
                beanDescRef: BeanDescription.Supplier,
                elementTypeDeserializer: TypeDeserializer?,
                elementDeserializer: ValueDeserializer<*>?,
            ): ValueDeserializer<*>? = type.takeIf { it.rawClass == LinkedList::class.java }
                ?.let { GuavaLikeLinkedListDeserializer(it, elementDeserializer) }
        })
    }
}

data class StdCounters(val v: List<List<Counter>>)
data class CustomCounters(val v: LinkedList<List<Counter>>)
data class StdTagged(val v: List<List<Tagged>>)
data class CustomTagged(val v: LinkedList<List<Tagged>>)
data class CustomTaggedNullable(val v: LinkedList<List<Tagged?>>)

class TmpStateProbe {
    private val out = StringBuilder()
    private val renderer: ObjectMapper = jsonMapper { addModule(kotlinModule()) }

    private fun newMapper(): ObjectMapper = jsonMapper {
        addModule(kotlinModule())
        addModule(GuavaLikeModule)
    }

    private fun line(name: String, block: () -> Any?) {
        val result = try {
            renderer.writeValueAsString(block())
        } catch (e: Throwable) {
            "!" + e.javaClass.simpleName
        }
        out.append(name).append(" => ").append(result).append('\n')
    }

    @Test
    fun run() {
        val counters = """{"v":[[{},{}],[{}]]}"""
        val tagged = """{"v":[[{}]]}"""
        val empty = """{"v":[]}"""

        for ((label, type) in listOf("std holder" to StdCounters::class.java, "custom holder" to CustomCounters::class.java)) {
            val mapper = newMapper()
            line("stateful leaf, $label, 1st read") { mapper.readValue(counters, type) }
            line("stateful leaf, $label, 2nd read") { mapper.readValue(counters, type) }
        }

        for ((label, type) in listOf(
            "std holder" to StdTagged::class.java,
            "custom holder" to CustomTagged::class.java,
            "custom holder, nullable leaf" to CustomTaggedNullable::class.java,
        )) {
            run {
                val mapper = newMapper()
                val a = mapper.readerFor(type).withAttribute("tag", "A").with(java.util.TimeZone.getTimeZone("Asia/Tokyo"))
                val b = mapper.readerFor(type).withAttribute("tag", "B").with(java.util.TimeZone.getTimeZone("UTC"))
                line("reader config, $label, A reads values") { a.readValue<Any>(tagged) }
                line("reader config, $label, then B reads values") { b.readValue<Any>(tagged) }
            }
            run {
                val mapper = newMapper()
                val a = mapper.readerFor(type).withAttribute("tag", "A").with(java.util.TimeZone.getTimeZone("Asia/Tokyo"))
                val b = mapper.readerFor(type).withAttribute("tag", "B").with(java.util.TimeZone.getTimeZone("UTC"))
                line("reader config, $label, A reads empty") { a.readValue<Any>(empty) }
                line("reader config, $label, then B reads values") { b.readValue<Any>(tagged) }
            }
        }

        val file = File(System.getProperty("probe.out") ?: "target/state-probe.txt")
        file.parentFile?.mkdirs()
        file.writeText(out.toString())
        println("STATEPROBE lines=" + out.lines().size + " -> " + file.absolutePath)
    }
}
