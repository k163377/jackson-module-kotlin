package bench

import tools.jackson.core.JsonParser
import tools.jackson.core.JsonToken
import tools.jackson.core.Version
import tools.jackson.databind.BeanDescription
import tools.jackson.databind.BeanProperty
import tools.jackson.databind.DeserializationConfig
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.JacksonModule
import tools.jackson.databind.ValueDeserializer
import tools.jackson.databind.deser.Deserializers
import tools.jackson.databind.deser.NullValueProvider
import tools.jackson.databind.deser.impl.NullsConstantProvider
import tools.jackson.databind.deser.std.StdDeserializer
import tools.jackson.databind.json.JsonMapper
import tools.jackson.databind.jsontype.TypeDeserializer
import tools.jackson.databind.type.CollectionType
import tools.jackson.module.kotlin.KotlinFeature
import tools.jackson.module.kotlin.kotlinModule
import java.util.LinkedList

// Same shapes as kogera-benchmark's extra.deser.Collections
class ArrayWrapper(val value: Array<Int>)
data class ListWrapper(val value: List<Int>)
data class MapWrapper(val value: Map<String, Int>)

// Nested shapes: the levels below the immediate contents are what this change is about
data class ListOfList(val value: List<List<Int>>)
data class MapOfList(val value: Map<String, List<Int>>)
data class ListOfMap(val value: List<Map<String, Int>>)
class ArrayOfArray(val value: Array<Array<Int>>)
data class ThreeLevels(val value: List<List<List<Int>>>)
data class ListOfNullableList(val value: List<List<Int?>>)

// Read through a container deserializer that does not contextualize an assigned content deserializer
data class LinkedOfList(val value: LinkedList<List<Int>>)

// Same as kogera-benchmark's main.deser.E_5P_Ctor
data class FiveProps(val p0: Int = -1, val p1: Int = -1, val p2: Int = -1, val p3: Int = -1, val p4: Int = -1)

object Mappers {
    @JvmStatic
    fun create(name: String): JsonMapper = when (name) {
        "Default" -> JsonMapper.builder().addModule(kotlinModule()).build()
        "StrictOff" -> JsonMapper.builder().addModule(kotlinModule { disable(KotlinFeature.StrictNullChecks) }).build()
        "NonContextualizing" -> JsonMapper.builder().addModule(kotlinModule()).addModule(NonContextualizingModule).build()
        else -> error("Unknown mapper: $name")
    }
}

object Inputs {
    private fun ints(n: Int) = (1..n).joinToString(",", "[", "]")

    @JvmField val flat = """{"value":${ints(5)}}"""
    @JvmField val flatMap = """{"value":{"foo":1,"bar":2,"baz":3,"qux":4,"quux":5}}"""
    @JvmField val nested = """{"value":[${(1..5).joinToString(",") { ints(5) }}]}"""
    @JvmField val nestedMapOfList = """{"value":{${(1..5).joinToString(",") { "\"k$it\":${ints(5)}" }}}}"""
    @JvmField val nestedListOfMap = """{"value":[${(1..5).joinToString(",") { """{"foo":1,"bar":2,"baz":3,"qux":4,"quux":5}""" }}]}"""
    @JvmField val threeLevels = """{"value":[${(1..3).joinToString(",") { "[${(1..3).joinToString(",") { ints(3) }}]" }}]}"""
    @JvmField val nestedLarge = """{"value":[${(1..100).joinToString(",") { ints(10) }}]}"""
    @JvmField val fiveProps = """{"p0":1,"p1":2,"p2":3,"p3":4,"p4":5}"""
}

/** Built from the assigned content deserializer and uses it without contextualizing it, as e.g. the Guava deserializers do. */
class NonContextualizingLinkedListDeserializer(
    private val type: CollectionType,
    private val valueDeser: ValueDeserializer<*>?,
    private val nuller: NullValueProvider? = null,
) : StdDeserializer<LinkedList<*>>(type) {
    override fun createContextual(ctxt: DeserializationContext, property: BeanProperty?): ValueDeserializer<*> {
        val deser = valueDeser ?: ctxt.findContextualValueDeserializer(type.contentType, property)
        return NonContextualizingLinkedListDeserializer(type, deser, findContentNullProvider(ctxt, property, deser))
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

object NonContextualizingModule : JacksonModule() {
    override fun getModuleName(): String = "NonContextualizingModule"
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
                ?.let { NonContextualizingLinkedListDeserializer(it, elementDeserializer) }
        })
    }
}
