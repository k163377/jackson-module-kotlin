import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.Nulls
import com.google.common.collect.ImmutableList
import tools.jackson.core.JsonParser
import tools.jackson.core.JsonToken
import tools.jackson.core.Version
import tools.jackson.databind.BeanProperty
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.JacksonModule
import tools.jackson.databind.ValueDeserializer
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.databind.deser.std.StdDeserializer
import tools.jackson.databind.introspect.NopAnnotationIntrospector
import tools.jackson.databind.json.JsonMapper
import tools.jackson.databind.module.SimpleModule
import tools.jackson.databind.util.StdConverter
import tools.jackson.datatype.guava.GuavaModule
import tools.jackson.module.kotlin.jacksonTypeRef
import tools.jackson.module.kotlin.kotlinModule
import tools.jackson.module.kotlin.readValue
import java.util.LinkedList

// --- 0. the feature itself, and the shapes reported in #1064
data class Plain(val v: List<List<Int>>)
data class NullableLeaf(val v: List<List<Int?>>)
data class NullableInner(val v: List<List<Int>?>)
data class Flat(val v: List<Int>)
data class Reported(
    val plain: Map<String, Any?>,
    val unwrapped: List<Map<String, Any?>>,
    val wrapped: Map<String, List<Map<String, Any?>>>,
)

// --- A. generic class: the nullability of T is decided by the caller
data class Grouped<T>(val groups: Map<String, List<T>>)

// --- B. a Guava collection in the middle (official jackson-datatype-guava)
data class Batches(val batches: List<ImmutableList<List<Int?>>>)
data class GuavaInner(val v: List<ImmutableList<Int>>)

// --- C. a custom deserializer registered for List: accepts a single value in place of an array
class SingleOrArray(private val content: ValueDeserializer<*>? = null) : StdDeserializer<List<*>>(List::class.java) {
    override fun createContextual(ctxt: DeserializationContext, property: BeanProperty?): ValueDeserializer<*> =
        SingleOrArray(ctxt.findContextualValueDeserializer(ctxt.contextualType.contentType, property))

    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): List<*> {
        if (!p.isExpectedStartArrayToken) return listOf(content!!.deserialize(p, ctxt))
        val result = ArrayList<Any?>()
        while (p.nextToken() != JsonToken.END_ARRAY) {
            result.add(if (p.currentToken() == JsonToken.VALUE_NULL) null else content!!.deserialize(p, ctxt))
        }
        return result
    }
}

// --- D. explicit annotations for the contents
class LenientInts : StdDeserializer<List<Int?>>(List::class.java) {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): List<Int?> {
        val result = ArrayList<Int?>()
        while (p.nextToken() != JsonToken.END_ARRAY) result.add(if (p.currentToken() == JsonToken.VALUE_NULL) null else p.intValue)
        return result
    }
}
class CsvToInts : StdConverter<String, List<Int>>() {
    override fun convert(value: String): List<Int> = value.split(",").map { it.trim().toInt() }
}
data class ContentAs(@param:JsonDeserialize(contentAs = LinkedList::class) val v: List<List<Int>>)
data class ContentUsing(@param:JsonDeserialize(contentUsing = LenientInts::class) val v: List<List<Int>>)
data class ContentConverter(@param:JsonDeserialize(contentConverter = CsvToInts::class) val v: List<List<Int>>)

// --- E. another module that inserts its own AnnotationIntrospector (as JAXB or Guice modules do)
class OtherAnnotations : JacksonModule() {
    override fun getModuleName() = "OtherAnnotations"
    override fun version(): Version = Version.unknownVersion()
    override fun setupModule(context: SetupContext) {
        context.insertAnnotationIntrospector(object : NopAnnotationIntrospector() {
            override fun version(): Version = Version.unknownVersion()
        })
    }
}

// --- F. leaf types with their own deserializer
@JsonDeserialize(using = MoneyDeserializer::class)
data class Money(val amount: Long)
class MoneyDeserializer : StdDeserializer<Money>(Money::class.java) {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Money = Money(p.valueAsString.removeSuffix("JPY").trim().toLong())
}
data class Prices(val v: List<List<Money>>)
data class Coin(val amount: Long)
class CoinDeserializer : StdDeserializer<Coin>(Coin::class.java) {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Coin = Coin(p.valueAsLong)
}
data class Wallets(val v: List<List<Coin>>)

// --- G. delegating creator
class Rows @JsonCreator(mode = JsonCreator.Mode.DELEGATING) constructor(val rows: List<List<Int>>)

// --- H. any-setter
data class Extras(@param:JsonAnySetter val extras: Map<String, List<Int?>>)
data class DeepExtras(@param:JsonAnySetter val extras: Map<String, List<List<Int>>>)


// --- K. more everyday shapes
enum class Color { RED }
data class ByColor(val v: java.util.EnumMap<Color, List<Int>>)
class DropNulls : StdConverter<List<List<Int?>>, List<List<Int>>>() {
    override fun convert(value: List<List<Int?>>): List<List<Int>> = value.map { it.filterNotNull() }
}
data class Sanitized(@param:JsonDeserialize(converter = DropNulls::class) val v: List<List<Int>>)
@com.fasterxml.jackson.annotation.JsonTypeInfo(use = com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME, property = "type")
@com.fasterxml.jackson.annotation.JsonSubTypes(com.fasterxml.jackson.annotation.JsonSubTypes.Type(Circle::class, name = "circle"))
sealed class Shape
data class Circle(val r: Int = 1) : Shape()
data class Shapes(val v: List<List<Shape>>)
@JvmInline value class UserId(val value: Long)
data class Members(val v: List<List<UserId>>)
data class Item(val name: String)
data class Orders(val v: List<List<Item>>)

fun main() {
    fun row(label: String, test: () -> Any?) {
        val result = try { test().toString() } catch (t: Throwable) { "!" + t.javaClass.simpleName }
        println("$label=$result")
    }
    fun mapper(vararg modules: JacksonModule, kotlinFirst: Boolean = true, configure: (JsonMapper.Builder) -> Unit = {}): JsonMapper =
        JsonMapper.builder().also { b ->
            if (kotlinFirst) b.addModule(kotlinModule())
            modules.forEach { b.addModule(it) }
            if (!kotlinFirst) b.addModule(kotlinModule())
            configure(b)
        }.build()

    val std = mapper()
    val inner = """{"v":[[null]]}"""
    val outer = """{"v":[null]}"""
    val valid = """{"v":[[1]]}"""

    row("0-nested-nonnull-inner-null") { std.readValue<Plain>(inner).v }
    row("0-nested-nonnull-valid") { std.readValue<Plain>(valid).v }
    row("0-nullable-leaf-inner-null") { std.readValue<NullableLeaf>(inner).v }
    row("0-nullable-inner-outer-null") { std.readValue<NullableInner>(outer).v }
    row("0-nullable-inner-inner-null") { std.readValue<NullableInner>(inner).v }
    row("0-reported-1064") {
        std.readValue<Reported>("""{"plain":{"target":null},"unwrapped":[{"target":null}],"wrapped":{"source":[{"target":null}]}}""")
    }

    row("A-generic-nullable-argument") { std.readValue("""{"groups":{"a":[null]}}""", jacksonTypeRef<Grouped<String?>>()).groups }
    row("A-generic-nonnull-argument") { std.readValue("""{"groups":{"a":[null]}}""", jacksonTypeRef<Grouped<String>>()).groups }

    for (kotlinFirst in listOf(true, false)) {
        val o = if (kotlinFirst) "kotlin-first" else "kotlin-last"
        val guava = mapper(GuavaModule(), kotlinFirst = kotlinFirst)
        row("B-guava-nullable-below-$o") { guava.readValue<Batches>("""{"batches":[[[null]]]}""").batches }
        row("B-guava-valid-$o") { guava.readValue<Batches>("""{"batches":[[[1]]]}""").batches }
        row("B-guava-element-null-$o") { guava.readValue<GuavaInner>(inner).v }

        val custom = mapper(SimpleModule().addDeserializer(List::class.java, SingleOrArray()), kotlinFirst = kotlinFirst)
        row("C-custom-list-valid-$o") { custom.readValue<Plain>(valid).v }
        row("C-custom-list-single-$o") { custom.readValue<Plain>("""{"v":5}""").v }
        row("C-custom-list-inner-null-$o") { custom.readValue<Plain>(inner).v }

        val other = mapper(OtherAnnotations(), kotlinFirst = kotlinFirst)
        row("E-other-introspector-inner-null-$o") { other.readValue<Plain>(inner).v }
        row("E-other-introspector-valid-$o") { other.readValue<Plain>(valid).v }
    }

    row("D-contentAs") { std.readValue<ContentAs>(valid).v.let { it.toString() + " " + it[0].javaClass.simpleName } }
    row("D-contentAs-inner-null") { std.readValue<ContentAs>(inner).v }
    row("D-contentUsing-lenient") { std.readValue<ContentUsing>("""{"v":[[1,null]]}""").v }
    row("D-contentConverter") { std.readValue<ContentConverter>("""{"v":["1,2","3"]}""").v }

    row("F-annotated-leaf-valid") { std.readValue<Prices>("""{"v":[["100 JPY"]]}""").v }
    row("F-annotated-leaf-inner-null") { std.readValue<Prices>(inner).v }
    val coins = mapper(SimpleModule().addDeserializer(Coin::class.java, CoinDeserializer()))
    row("F-registered-leaf-valid") { coins.readValue<Wallets>("""{"v":[[5]]}""").v }
    row("F-registered-leaf-inner-null") { coins.readValue<Wallets>(inner).v }

    row("G-delegating-inner-null") { std.readValue<Rows>("[[null]]").rows }
    row("G-delegating-valid") { std.readValue<Rows>("[[1]]").rows }

    row("H-any-setter-nullable-leaf") { std.readValue<Extras>("""{"a":[null]}""").extras }
    row("H-any-setter-deep-null") { std.readValue<DeepExtras>("""{"a":[[null]]}""").extras }

    val skip = mapper { it.changeDefaultNullHandling { n -> n.withContentNulls(Nulls.SKIP) } }
    row("J-global-skip-flat") { skip.readValue<Flat>("""{"v":[1,null]}""").v }
    row("J-global-skip-nested") { skip.readValue<Plain>("""{"v":[[1,null]]}""").v }
    row("J-global-skip-nullable-leaf") { skip.readValue<NullableLeaf>("""{"v":[[1,null]]}""").v }

    row("K-enummap-valid") { std.readValue<ByColor>("""{"v":{"RED":[1]}}""").v }
    row("K-enummap-inner-null") { std.readValue<ByColor>("""{"v":{"RED":[null]}}""").v }
    row("K-converter-drops-nulls") { std.readValue<Sanitized>("""{"v":[[1,null]]}""").v }
    row("K-polymorphic-valid") { std.readValue<Shapes>("""{"v":[[{"type":"circle","r":2}]]}""").v }
    row("K-polymorphic-inner-null") { std.readValue<Shapes>(inner).v }
    row("K-value-class-valid") { std.readValue<Members>(valid).v }
    row("K-value-class-inner-null") { std.readValue<Members>(inner).v }
    row("K-data-class-valid") { std.readValue<Orders>("""{"v":[[{"name":"a"}]]}""").v }
    row("K-data-class-inner-null") { std.readValue<Orders>(inner).v }
}
