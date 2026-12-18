package tools.jackson.module.kotlin.probe

import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonSetter
import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.Nulls
import tools.jackson.core.JsonParser
import tools.jackson.core.JsonToken
import tools.jackson.databind.DatabindException
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.DeserializationFeature
import tools.jackson.databind.ObjectMapper
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.databind.deser.std.StdDeserializer
import tools.jackson.databind.util.StdConverter
import tools.jackson.module.kotlin.KotlinFeature
import tools.jackson.module.kotlin.jacksonTypeRef
import tools.jackson.module.kotlin.jsonMapper
import tools.jackson.module.kotlin.kotlinModule
import tools.jackson.core.Version
import tools.jackson.databind.BeanDescription
import tools.jackson.databind.BeanProperty
import tools.jackson.databind.DeserializationConfig
import tools.jackson.databind.JacksonModule
import tools.jackson.databind.JsonNode
import tools.jackson.databind.ValueDeserializer
import tools.jackson.databind.deser.Deserializers
import tools.jackson.databind.deser.NullValueProvider
import tools.jackson.databind.deser.impl.NullsConstantProvider
import tools.jackson.databind.jsontype.TypeDeserializer
import tools.jackson.databind.module.SimpleModule
import tools.jackson.databind.type.CollectionType
import java.io.File
import java.util.EnumMap
import java.util.LinkedList
import java.util.Optional
import java.util.SortedMap
import java.util.TreeMap
import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicReference
import kotlin.reflect.KClass
import kotlin.reflect.KType
import kotlin.reflect.KTypeParameter
import kotlin.reflect.KTypeProjection
import kotlin.reflect.KVariance
import kotlin.reflect.full.isSubclassOf
import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.primaryConstructor
import kotlin.reflect.typeOf
import kotlin.test.Test

// ---- added for the zero-based review ----
data class Rec1(val name: String, val children: List<List<Rec1>> = emptyList(), val byKey: Map<String, List<Rec1?>> = emptyMap())

class CsvToInts : StdConverter<String, List<Int>>() {
    override fun convert(value: String): List<Int> = value.split(",").map { it.toInt() }
}

class WholeConv : StdConverter<String, List<List<Int>>>() {
    override fun convert(value: String): List<List<Int>> = value.split(";").map { row -> row.split(",").map { it.toInt() } }
}

data class Conv1(@param:JsonDeserialize(contentConverter = CsvToInts::class) val v: List<List<Int>>)
data class Conv2(@param:JsonDeserialize(converter = WholeConv::class) val v: List<List<Int>>)
data class Conv3(@param:JsonDeserialize(contentConverter = CsvToInts::class) val v: Map<String, List<Int>>)
data class TI1(@param:JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.WRAPPER_ARRAY) val v: List<List<Int>>)
data class TI2(@param:JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.WRAPPER_ARRAY) val v: List<List<Int?>>)
data class LL1(val v: LinkedList<List<Int>>)
data class LL2(val v: LinkedList<List<Int?>>)
data class LL3(val v: List<LinkedList<List<Int>>>)
data class LL4(val v: LinkedList<Int>)
class AnyP5(@param:JsonAnySetter val extras: Map<String, List<Int>?>)
class AnyP6(@param:JsonAnySetter val extras: Map<String, List<List<Int>>>)
class AnyP7(@param:JsonAnySetter val extras: Map<String, Map<String, Int?>>)
class Deleg3 @JsonCreator(mode = JsonCreator.Mode.DELEGATING) constructor(val v: Map<String, List<Int>>)
data class Deep1(val v: Map<String, List<Array<Map<String, List<Int>>>>>)
data class Deep2(val v: List<List<List<Int>>?>)
data class Deep3(val v: List<List<List<Int>?>?>)
data class Deep4(val v: List<List<List<List<Int?>>>>)
class ABQ1(val v: ArrayBlockingQueue<List<Int>>)
data class Jdk1(val v: TreeMap<String, List<Int>>)
data class Jdk2(val v: LinkedHashSet<List<Int>>)
data class Jdk3(val v: java.util.ArrayDeque<List<Int>>)
data class Jdk4(val v: CopyOnWriteArrayList<List<Int?>>)
data class Kt1(val v: MutableSet<MutableList<Int>>)
data class Kt2(val v: MutableMap<String, MutableList<Int?>>)
data class Kt3(val v: Collection<Collection<Int>>)
data class VC6(val v: List<WrapsList>)
data class Bound1<T : Any>(val v: List<List<T>>)
data class Outer3(val inner: Map<String, List<Inner2>>)

/** Keeps a registered instance, as SimpleModule.addDeserializer does: an assigned content deserializer never reaches it. */
class SimpleLinkedListDeserializer(
    private val nuller: NullValueProvider? = null,
    private val valueDeser: ValueDeserializer<*>? = null,
) : StdDeserializer<LinkedList<*>>(LinkedList::class.java) {
    override fun createContextual(ctxt: DeserializationContext, property: BeanProperty?): ValueDeserializer<*> {
        val contentType = ctxt.contextualType.contentType
        val deser = ctxt.findContextualValueDeserializer(contentType, property)
        return SimpleLinkedListDeserializer(findContentNullProvider(ctxt, property, deser), deser)
    }

    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): LinkedList<*> = readInto(p, ctxt, valueDeser!!, nuller)
}

/** Built from the assigned content deserializer and uses it without contextualizing it, as e.g. Guava deserializers do. */
class GuavaLikeLinkedListDeserializer(
    private val type: CollectionType,
    private val valueDeser: ValueDeserializer<*>?,
    private val nuller: NullValueProvider? = null,
) : StdDeserializer<LinkedList<*>>(type) {
    override fun createContextual(ctxt: DeserializationContext, property: BeanProperty?): ValueDeserializer<*> {
        val deser = valueDeser ?: ctxt.findContextualValueDeserializer(type.contentType, property)
        return GuavaLikeLinkedListDeserializer(type, deser, findContentNullProvider(ctxt, property, deser))
    }

    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): LinkedList<*> = readInto(p, ctxt, valueDeser!!, nuller)
}

private fun readInto(p: JsonParser, ctxt: DeserializationContext, deser: ValueDeserializer<*>, nuller: NullValueProvider?): LinkedList<*> {
    val result = LinkedList<Any?>()
    while (p.nextToken() != JsonToken.END_ARRAY) {
        if (p.currentToken() == JsonToken.VALUE_NULL) {
            if (NullsConstantProvider.isSkipper(nuller)) continue
            result.add(nuller?.getNullValue(ctxt))
        } else {
            result.add(deser.deserialize(p, ctxt))
        }
    }
    return result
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

// ---- flat ----
data class F1(val v: List<Int>)
data class F2(val v: List<Int?>)
class F3(val v: Array<Int>)
data class F4(val v: Map<String, Int>)
data class F5(val v: Map<String, Int?>)
data class F6(val v: Set<String>)
class F7(val v: IntArray)
data class F8(val v: List<String>)
class F9(val v: Array<String>)
data class F10(val v: List<Int>?)
data class F11(val v: List<Int> = listOf(9))

// ---- nested ----
data class N1(val v: List<List<Int>>)
data class N2(val v: List<List<Int?>>)
data class N3(val v: List<List<Int>?>)
data class N4(val v: List<List<Int?>?>)
data class N5(val v: List<Map<String, Any?>>)
data class N6(val v: List<Map<String, Any>>)
data class N7(val v: Map<String, List<Int>>)
data class N8(val v: Map<String, List<Int?>>)
data class N9(val v: Map<String, Map<String, Int>>)
data class N10(val v: Map<String, Map<String, Int?>>)
class N11(val v: Array<Array<Int>>)
class N12(val v: Array<Array<Int?>>)
data class N13(val v: List<Array<Int>>)
class N14(val v: Array<List<Int?>>)
data class N15(val v: List<List<List<Int>>>)
data class N16(val v: List<List<List<Int?>>>)
data class N17(val v: List<IntArray>)
data class N18(val v: List<List<String>>)
data class N19(val v: List<List<String?>>)
class N20(val v: Array<Array<String>>)
data class N21(val v: List<Set<Int>>)
data class N22(val v: Map<String, Array<String?>>)
data class N23(val v: List<List<Int>>?)
data class N24(val v: List<List<Int>> = listOf(listOf(9)))
data class N25(val v: Map<String, List<Map<String, Any?>>>?)
data class N26(val v: List<List<List<Int>?>>)
data class N27(val v: List<Map<String, List<Int>>>)
data class N28(val v: Map<String, Map<String, List<String?>>>)
class N29(val v: Array<Array<String?>>)
data class N30(val v: List<List<Any>>)
data class N31(val v: List<List<Any?>>)

// ---- explicit annotations ----
data class A1(@param:JsonSetter(contentNulls = Nulls.SKIP) val v: List<List<Int>>)
data class A2(@param:JsonSetter(contentNulls = Nulls.SKIP) val v: List<List<Int?>>)
data class A3(@param:JsonSetter(contentNulls = Nulls.FAIL) val v: List<List<Int?>>)
data class A4(@param:JsonSetter(contentNulls = Nulls.AS_EMPTY) val v: List<List<Int>>)
data class A5(@param:JsonSetter(nulls = Nulls.SKIP) val v: List<List<Int>> = listOf(listOf(9)))
data class A6(@param:JsonSetter(contentNulls = Nulls.SKIP) val v: List<Int>)
data class A7(@param:JsonSetter(contentNulls = Nulls.SET) val v: List<List<Int>>)
data class A8(@param:JsonSetter(contentNulls = Nulls.SKIP) val v: Map<String, List<Int?>>)
data class A9(@param:JsonSetter(contentNulls = Nulls.FAIL) val v: List<Map<String, Any?>>)

class NullTolerantIntList : StdDeserializer<List<Int?>>(List::class.java) {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): List<Int?> {
        val result = ArrayList<Int?>()
        while (p.nextToken() != JsonToken.END_ARRAY) {
            result.add(if (p.currentToken() == JsonToken.VALUE_NULL) null else p.intValue)
        }
        return result
    }
}

class WholeDeser : StdDeserializer<List<List<Int?>>>(List::class.java) {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): List<List<Int?>> {
        p.skipChildren()
        return listOf(listOf(42, null))
    }
}

class PlusOne : StdConverter<Int, Int>() {
    override fun convert(value: Int): Int = value + 1
}

data class D1(@param:JsonDeserialize(contentUsing = NullTolerantIntList::class) val v: List<List<Int>>)
data class D2(@param:JsonDeserialize(contentAs = LinkedList::class) val v: List<List<Int>>)
data class D3(@param:JsonDeserialize(contentConverter = PlusOne::class) val v: List<Int>)
data class D4(@param:JsonDeserialize(using = WholeDeser::class) val v: List<List<Int>>)
data class D5(@param:JsonDeserialize(`as` = LinkedList::class) val v: List<List<Int>>)
data class D6(@param:JsonFormat(with = [JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY]) val v: List<List<Int>>)
data class D7(@param:JsonDeserialize(contentAs = LinkedList::class) val v: List<List<Int?>>)

// ---- creators and other property kinds ----
class AnyP1(@param:JsonAnySetter val extras: Map<String, List<Int>>)
class AnyP2(@param:JsonAnySetter val extras: Map<String, List<Int?>>)
class AnyP3(@param:JsonAnySetter val extras: Map<String, Int>)
class AnyP4(@param:JsonAnySetter val extras: Map<String, Int?>)
class Deleg1 @JsonCreator(mode = JsonCreator.Mode.DELEGATING) constructor(val v: List<List<Int>>)
class Deleg2 @JsonCreator(mode = JsonCreator.Mode.DELEGATING) constructor(val v: List<Int>)
class Fact1 private constructor(val v: List<List<Int>>) {
    companion object {
        @JvmStatic
        @JsonCreator
        fun create(v: List<List<Int>>): Fact1 = Fact1(v)
    }
}
class Fact2 private constructor(val v: List<List<Int?>>) {
    companion object {
        @JvmStatic
        @JsonCreator
        fun create(v: List<List<Int?>>): Fact2 = Fact2(v)
    }
}
data class Gen1<T>(val v: List<T>)
data class Gen2<T>(val v: List<List<T>>)
data class Gen3<T>(val v: T)
data class Gen4<T>(val v: Map<String, List<T>>)
data class Opt1(val v: Optional<List<Int>>)
data class Opt2(val v: Optional<List<List<Int>>>)
class AR1(val v: AtomicReference<List<Int>>)
enum class E { A, B }
class EM1(val v: EnumMap<E, List<Int>>)
data class EM2(val v: Map<E, List<Int?>>)

@JvmInline
value class Wrapped(val i: Int)

@JvmInline
value class WrapsList(val l: List<List<Int>>)

@JvmInline
value class WrapsNullable(val i: Int?)

data class VC1(val v: List<List<Wrapped>>)
data class VC2(val v: List<List<Wrapped?>>)
data class VC3(val v: WrapsList)
data class VC4(val v: List<List<WrapsNullable>>)
data class VC5(val v: Map<String, List<Wrapped>>)

class MyList<E> : ArrayList<E>()
data class Sub1(val v: MyList<List<Int>>)
data class Sub2(val v: List<MyList<Int>>)
data class KDeque1(val v: kotlin.collections.ArrayDeque<List<Int>>)
class Seq1(val v: Sequence<List<Int>>)
data class Pair1(val v: Pair<List<Int>, List<Int?>>)
data class In1(val v: MutableList<in List<Int>>)
data class Star1(val v: List<*>)
data class Out1(val v: List<out List<Int>>)
data class In2(val v: List<MutableList<in Int>>)
data class Star2(val v: List<List<*>>)

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
@JsonSubTypes(JsonSubTypes.Type(Dog::class, name = "dog"))
interface Animal
data class Dog(val name: String) : Animal
data class Poly1(val v: List<List<Animal>>)
data class Poly2(val v: List<List<Animal?>>)

class Body1 {
    var v: List<List<Int>> = emptyList()
}

class Body2 {
    @set:JsonSetter(contentNulls = Nulls.FAIL)
    var v: List<List<Int?>> = emptyList()
}

class Body3 {
    lateinit var v: Map<String, List<Int>>
}

data class Mix1(val a: List<List<Int>>, val b: List<List<Int?>>)
data class Inner1(val v: List<List<Int>>)
data class Inner2(val v: List<Int?>)
data class Outer1(val inner: List<Inner1>)
data class Outer2(val inner: List<List<Inner2>>)
data class Conc1(val v: ArrayList<HashMap<String, Int>>)
data class Sorted1(val v: SortedMap<String, List<Int>>)
data class Coll1(val v: Collection<List<Int>>)
data class Iter1(val v: Iterable<List<Int>>)
data class MutL1(val v: MutableList<MutableList<Int>>)
typealias IntLists = List<List<Int>>
data class TA1(val v: IntLists)
class VA1(vararg val v: List<Int>)
class VA2(vararg val v: List<Int?>)
data class Two1(val a: List<List<Int>>, val b: Map<String, List<String?>>, val c: Int)

class TmpDiffProbe {
    private val out = StringBuilder()
    private val renderer: ObjectMapper = jsonMapper { addModule(kotlinModule()) }

    private val mappers: Map<String, ObjectMapper> = run {
        strictNullChecksForced = null
        val asConfigured = buildMappers()
        strictNullChecksForced = false
        val off = buildMappers().mapKeys { it.key + "/off" }
        strictNullChecksForced = null
        asConfigured + off
    }

    private fun buildMappers(): Map<String, ObjectMapper> = linkedMapOf(
        "default" to jsonMapper { addModule(km()) },
        "strictOff" to jsonMapper { addModule(km { disable(KotlinFeature.StrictNullChecks) }) },
        "globalSkip" to jsonMapper {
            addModule(km())
            changeDefaultNullHandling { it.withContentNulls(Nulls.SKIP) }
        },
        "globalFail" to jsonMapper {
            addModule(km())
            changeDefaultNullHandling { it.withContentNulls(Nulls.FAIL) }
        },
        "listOvSkip" to jsonMapper {
            addModule(km())
            withConfigOverride(List::class.java) { it.setNullHandling(JsonSetter.Value.forContentNulls(Nulls.SKIP)) }
        },
        "mapOvSkip" to jsonMapper {
            addModule(km())
            withConfigOverride(Map::class.java) { it.setNullHandling(JsonSetter.Value.forContentNulls(Nulls.SKIP)) }
        },
        "listOvFail" to jsonMapper {
            addModule(km())
            withConfigOverride(List::class.java) { it.setNullHandling(JsonSetter.Value.forContentNulls(Nulls.FAIL)) }
        },
        "nullToEmpty" to jsonMapper {
            addModule(km { enable(KotlinFeature.NullToEmptyCollection); enable(KotlinFeature.NullToEmptyMap) })
        },
        "primLenient" to jsonMapper {
            addModule(km())
            disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
        },
        "strictOffGlobalFail" to jsonMapper {
            addModule(km { disable(KotlinFeature.StrictNullChecks) })
            changeDefaultNullHandling { it.withContentNulls(Nulls.FAIL) }
        },
        "absMap" to jsonMapper {
            addModule(km())
            addModule(SimpleModule().addAbstractTypeMapping(List::class.java, LinkedList::class.java))
        },
        "llSimple" to jsonMapper {
            addModule(km())
            addModule(SimpleModule().addDeserializer(LinkedList::class.java, SimpleLinkedListDeserializer()))
        },
        "llGuavaLike" to jsonMapper {
            addModule(km())
            addModule(GuavaLikeModule)
        },
        "singleAsArray" to jsonMapper {
            addModule(km())
            enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        },
    )

    // ---- the behavior StrictNullChecks should have, computed from the Kotlin type and the input alone ----

    private class Resolved(val type: KType, val nullable: Boolean)

    private fun KType.resolve(subst: Map<String, KTypeProjection>): Resolved? {
        val parameter = classifier as? KTypeParameter ?: return Resolved(this, isMarkedNullable)
        val actual = subst[parameter.name]?.type ?: return null
        return Resolved(actual, isMarkedNullable || actual.isMarkedNullable)
    }

    private fun KClass<*>.substitutions(type: KType): Map<String, KTypeProjection> =
        typeParameters.map { it.name }.zip(type.arguments).toMap()

    /** Whether [node] holds a null where [declared] says non-null, at any depth. */
    private fun violates(declared: KType, node: JsonNode, subst: Map<String, KTypeProjection>): Boolean {
        val type = declared.resolve(subst)?.type ?: return false
        val kClass = type.classifier as? KClass<*> ?: return false

        if (kClass == Optional::class || kClass == AtomicReference::class) {
            return type.arguments.firstOrNull()?.type?.let { violates(it, node, subst) } ?: false
        }

        val elements: Iterable<JsonNode>
        val projection: KTypeProjection?
        when {
            node.isArray && (kClass.java.isArray || kClass.isSubclassOf(Iterable::class) || kClass.isSubclassOf(Sequence::class)) -> {
                elements = node
                projection = type.arguments.getOrNull(0)
            }
            node.isObject && kClass.isSubclassOf(Map::class) -> {
                elements = node.propertyStream().map { it.value }.toList()
                projection = type.arguments.getOrNull(1)
            }
            node.isObject -> return beanViolates(type, kClass, node)
            else -> return false
        }
        if (projection == null || projection.variance == KVariance.IN) return false
        val content = projection.type?.resolve(subst) ?: return false

        return elements.any { if (it.isNull) !content.nullable else violates(content.type, it, subst) }
    }

    private fun beanViolates(type: KType, kClass: KClass<*>, node: JsonNode): Boolean {
        val subst = kClass.substitutions(type)
        val parameters = (kClass.primaryConstructor ?: kClass.constructors.firstOrNull())?.parameters.orEmpty()
        return node.propertyStream().toList().any { (name, value) ->
            val declared = parameters.find { it.name == name }?.type
                ?: kClass.memberProperties.find { it.name == name }?.returnType
            declared != null && !value.isNull && violates(declared, value, subst)
        }
    }

    private fun ideal(type: KType, json: String, whole: Boolean): String {
        val kClass = type.classifier as? KClass<*> ?: return "-"
        if (kClass.java.isArray || kClass.isSubclassOf(Iterable::class) || kClass.isSubclassOf(Map::class)) return "-"
        val root = renderer.readTree(json)
        val violated = if (whole) {
            val parameter = (kClass.primaryConstructor ?: kClass.constructors.first()).parameters.single()
            violates(parameter.type, root, kClass.substitutions(type))
        } else {
            beanViolates(type, kClass, root)
        }
        return if (violated) "REJECT" else "ACCEPT"
    }

    private fun render(value: Any?): String = try {
        renderer.writeValueAsString(value)
    } catch (e: Throwable) {
        "<unrenderable ${value?.javaClass?.simpleName}>"
    }

    private fun describe(e: Throwable): String {
        val path = (e as? DatabindException)?.pathReference ?: ""
        return "!" + e.javaClass.simpleName + (if (path.isEmpty()) "" else " @ $path")
    }

    private inline fun <reified T> whole(name: String, vararg inputs: String) = case<T>(name, *inputs, whole = true)

    private inline fun <reified T> case(name: String, vararg inputs: String, whole: Boolean = false) {
        val ref = jacksonTypeRef<T>()
        val type = typeOf<T>()
        for ((mapperName, mapper) in mappers) {
            for (json in inputs) {
                val result = try {
                    render(mapper.readValue(json, ref))
                } catch (e: Throwable) {
                    describe(e)
                }
                // What the type alone says; only meaningful where nothing is configured or annotated.
                val ideal = if (mapperName == "default") ideal(type, json, whole) else "-"
                out.append(mapperName).append(" | ").append(name).append(" | ").append(json)
                    .append(" | ").append(ideal).append(" => ").append(result).append('\n')
            }
        }
    }

    @Test
    fun run() {
        val l1 = arrayOf("""{"v":[1]}""", """{"v":[null]}""", """{"v":null}""", """{}""", """{"v":[]}""")
        val m1 = arrayOf("""{"v":{"a":1}}""", """{"v":{"a":null}}""", """{"v":null}""", """{}""")
        val s1 = arrayOf("""{"v":["x"]}""", """{"v":[null]}""", """{"v":null}""", """{}""")
        case<F1>("F1 List<Int>", *l1)
        case<F2>("F2 List<Int?>", *l1)
        case<F3>("F3 Array<Int>", *l1)
        case<F4>("F4 Map<String,Int>", *m1)
        case<F5>("F5 Map<String,Int?>", *m1)
        case<F6>("F6 Set<String>", *s1)
        case<F7>("F7 IntArray", *l1)
        case<F8>("F8 List<String>", *s1)
        case<F9>("F9 Array<String>", *s1)
        case<F10>("F10 List<Int>?", *l1)
        case<F11>("F11 List<Int>=default", *l1)

        val l2 = arrayOf("""{"v":[[1]]}""", """{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[1],[2,null]]}""", """{"v":null}""", """{}""", """{"v":[[]]}""")
        val ls2 = arrayOf("""{"v":[["x"]]}""", """{"v":[null]}""", """{"v":[[null]]}""", """{"v":[["x"],["y",null]]}""", """{"v":null}""", """{}""")
        val lm = arrayOf("""{"v":[{"a":1}]}""", """{"v":[null]}""", """{"v":[{"a":null}]}""", """{"v":null}""", """{}""")
        val ml = arrayOf("""{"v":{"a":[1]}}""", """{"v":{"a":null}}""", """{"v":{"a":[null]}}""", """{"v":null}""", """{}""")
        val mm = arrayOf("""{"v":{"a":{"b":1}}}""", """{"v":{"a":null}}""", """{"v":{"a":{"b":null}}}""", """{"v":null}""")
        val l3 = arrayOf("""{"v":[[[1]]]}""", """{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[1]],[[2],[3,null]]]}""")
        case<N1>("N1 List<List<Int>>", *l2)
        case<N2>("N2 List<List<Int?>>", *l2)
        case<N3>("N3 List<List<Int>?>", *l2)
        case<N4>("N4 List<List<Int?>?>", *l2)
        case<N5>("N5 List<Map<String,Any?>>", *lm)
        case<N6>("N6 List<Map<String,Any>>", *lm)
        case<N7>("N7 Map<String,List<Int>>", *ml)
        case<N8>("N8 Map<String,List<Int?>>", *ml)
        case<N9>("N9 Map<String,Map<String,Int>>", *mm)
        case<N10>("N10 Map<String,Map<String,Int?>>", *mm)
        case<N11>("N11 Array<Array<Int>>", *l2)
        case<N12>("N12 Array<Array<Int?>>", *l2)
        case<N13>("N13 List<Array<Int>>", *l2)
        case<N14>("N14 Array<List<Int?>>", *l2)
        case<N15>("N15 List<List<List<Int>>>", *l3)
        case<N16>("N16 List<List<List<Int?>>>", *l3)
        case<N17>("N17 List<IntArray>", *l2)
        case<N18>("N18 List<List<String>>", *ls2)
        case<N19>("N19 List<List<String?>>", *ls2)
        case<N20>("N20 Array<Array<String>>", *ls2)
        case<N21>("N21 List<Set<Int>>", *l2)
        case<N22>("N22 Map<String,Array<String?>>", """{"v":{"a":["x"]}}""", """{"v":{"a":null}}""", """{"v":{"a":[null]}}""")
        case<N23>("N23 List<List<Int>>?", *l2)
        case<N24>("N24 List<List<Int>>=default", *l2)
        case<N25>(
            "N25 Map<String,List<Map<String,Any?>>>?",
            """{"v":{"s":[{"t":1}]}}""", """{"v":{"s":[{"t":null}]}}""", """{"v":{"s":[null]}}""", """{"v":{"s":null}}""", """{"v":null}""",
        )
        case<N26>("N26 List<List<List<Int>?>>", *l3)
        case<N27>(
            "N27 List<Map<String,List<Int>>>",
            """{"v":[{"a":[1]}]}""", """{"v":[null]}""", """{"v":[{"a":null}]}""", """{"v":[{"a":[null]}]}""",
        )
        case<N28>(
            "N28 Map<String,Map<String,List<String?>>>",
            """{"v":{"a":{"b":["x"]}}}""", """{"v":{"a":null}}""", """{"v":{"a":{"b":null}}}""", """{"v":{"a":{"b":[null]}}}""",
        )
        case<N29>("N29 Array<Array<String?>>", *ls2)
        case<N30>("N30 List<List<Any>>", *l2, """{"v":[[{"a":null}]]}""", """{"v":[[[null]]]}""")
        case<N31>("N31 List<List<Any?>>", *l2, """{"v":[[{"a":null}]]}""", """{"v":[[[null]]]}""")

        case<A1>("A1 @contentNulls=SKIP List<List<Int>>", *l2)
        case<A2>("A2 @contentNulls=SKIP List<List<Int?>>", *l2)
        case<A3>("A3 @contentNulls=FAIL List<List<Int?>>", *l2)
        case<A4>("A4 @contentNulls=AS_EMPTY List<List<Int>>", *l2)
        case<A5>("A5 @nulls=SKIP List<List<Int>>=default", *l2)
        case<A6>("A6 @contentNulls=SKIP List<Int>", *l1)
        case<A7>("A7 @contentNulls=SET List<List<Int>>", *l2)
        case<A8>("A8 @contentNulls=SKIP Map<String,List<Int?>>", *ml)
        case<A9>("A9 @contentNulls=FAIL List<Map<String,Any?>>", *lm)

        case<D1>("D1 contentUsing List<List<Int>>", *l2)
        case<D2>("D2 contentAs=LinkedList List<List<Int>>", *l2)
        case<D3>("D3 contentConverter List<Int>", *l1)
        case<D4>("D4 using List<List<Int>>", *l2)
        case<D5>("D5 as=LinkedList List<List<Int>>", *l2)
        case<D6>("D6 ACCEPT_SINGLE List<List<Int>>", *l2, """{"v":[1]}""", """{"v":1}""")
        case<D7>("D7 contentAs=LinkedList List<List<Int?>>", *l2)

        val any = arrayOf("""{"a":[1]}""", """{"a":[null]}""", """{"a":null}""", """{}""")
        whole<AnyP1>("AnyP1 @JsonAnySetter Map<String,List<Int>>", *any)
        whole<AnyP2>("AnyP2 @JsonAnySetter Map<String,List<Int?>>", *any)
        whole<AnyP3>("AnyP3 @JsonAnySetter Map<String,Int>", """{"a":1}""", """{"a":null}""")
        whole<AnyP4>("AnyP4 @JsonAnySetter Map<String,Int?>", """{"a":1}""", """{"a":null}""")
        whole<Deleg1>("Deleg1 List<List<Int>>", """[[1]]""", """[null]""", """[[null]]""")
        whole<Deleg2>("Deleg2 List<Int>", """[1]""", """[null]""")
        case<Fact1>("Fact1 List<List<Int>>", *l2)
        case<Fact2>("Fact2 List<List<Int?>>", *l2)
        case<Gen1<Int>>("Gen1<Int> List<T>", *l1)
        case<Gen1<Int?>>("Gen1<Int?> List<T>", *l1)
        case<Gen1<List<Int>>>("Gen1<List<Int>> List<T>", *l2)
        case<Gen2<Int>>("Gen2<Int> List<List<T>>", *l2)
        case<Gen2<Int?>>("Gen2<Int?> List<List<T>>", *l2)
        case<Gen3<List<List<Int>>>>("Gen3<List<List<Int>>> T", *l2)
        case<Gen4<Int>>("Gen4<Int> Map<String,List<T>>", *ml)
        case<Opt1>("Opt1 Optional<List<Int>>", *l1)
        case<Opt2>("Opt2 Optional<List<List<Int>>>", *l2)
        case<AR1>("AR1 AtomicReference<List<Int>>", *l1)
        val em = arrayOf("""{"v":{"A":[1]}}""", """{"v":{"A":null}}""", """{"v":{"A":[null]}}""")
        case<EM1>("EM1 EnumMap<E,List<Int>>", *em)
        case<EM2>("EM2 Map<E,List<Int?>>", *em)

        case<VC1>("VC1 List<List<Wrapped>>", *l2)
        case<VC2>("VC2 List<List<Wrapped?>>", *l2)
        case<VC3>("VC3 WrapsList", *l2)
        case<VC4>("VC4 List<List<WrapsNullable>>", *l2)
        case<VC5>("VC5 Map<String,List<Wrapped>>", *ml)

        case<Sub1>("Sub1 MyList<List<Int>>", *l2)
        case<Sub2>("Sub2 List<MyList<Int>>", *l2)
        case<KDeque1>("KDeque1 ArrayDeque<List<Int>>", *l2)
        case<Seq1>("Seq1 Sequence<List<Int>>", *l2)
        case<Pair1>(
            "Pair1 Pair<List<Int>,List<Int?>>",
            """{"v":{"first":[1],"second":[2]}}""", """{"v":{"first":[null],"second":[2]}}""", """{"v":{"first":[1],"second":[null]}}""",
        )
        case<In1>("In1 MutableList<in List<Int>>", *l2)
        case<Star1>("Star1 List<*>", *l2)
        case<Out1>("Out1 List<out List<Int>>", *l2)
        case<In2>("In2 List<MutableList<in Int>>", *l2)
        case<Star2>("Star2 List<List<*>>", *l2)

        val poly = arrayOf("""{"v":[[{"@type":"dog","name":"rex"}]]}""", """{"v":[null]}""", """{"v":[[null]]}""")
        case<Poly1>("Poly1 List<List<Animal>>", *poly)
        case<Poly2>("Poly2 List<List<Animal?>>", *poly)

        case<Body1>("Body1 var List<List<Int>>", *l2)
        case<Body2>("Body2 @set:contentNulls=FAIL var List<List<Int?>>", *l2)
        case<Body3>("Body3 lateinit Map<String,List<Int>>", *ml)

        case<Mix1>(
            "Mix1 a:List<List<Int>> b:List<List<Int?>>",
            """{"a":[[1]],"b":[[null]]}""", """{"a":[[null]],"b":[[1]]}""", """{"a":[null],"b":[[1]]}""", """{"a":[[1]],"b":[null]}""",
        )
        case<Outer1>("Outer1 List<Inner1(List<List<Int>>)>", """{"inner":[{"v":[[1]]}]}""", """{"inner":[{"v":[[null]]}]}""", """{"inner":[null]}""")
        case<Outer2>(
            "Outer2 List<List<Inner2(List<Int?>)>>",
            """{"inner":[[{"v":[1]}]]}""", """{"inner":[[{"v":[null]}]]}""", """{"inner":[[null]]}""", """{"inner":[null]}""",
        )
        case<Conc1>("Conc1 ArrayList<HashMap<String,Int>>", *lm)
        case<Sorted1>("Sorted1 SortedMap<String,List<Int>>", *ml)
        case<Coll1>("Coll1 Collection<List<Int>>", *l2)
        case<Iter1>("Iter1 Iterable<List<Int>>", *l2)
        case<MutL1>("MutL1 MutableList<MutableList<Int>>", *l2)
        case<TA1>("TA1 typealias List<List<Int>>", *l2)
        case<VA1>("VA1 vararg List<Int>", *l2)
        case<VA2>("VA2 vararg List<Int?>", *l2)
        case<Two1>(
            "Two1 a:List<List<Int>> b:Map<String,List<String?>> c:Int",
            """{"a":[[1]],"b":{"k":["x",null]},"c":1}""", """{"a":[[null]],"b":{"k":["x"]},"c":1}""", """{"a":[[1]],"b":{"k":null},"c":1}""",
        )

        // ---- added for the zero-based review ----
        case<Rec1>(
            "Rec1 recursive List<List<Rec1>>, Map<String,List<Rec1?>>",
            """{"name":"a","children":[[{"name":"b","children":[[{"name":"c"}]]}]],"byKey":{"k":[{"name":"d"},null]}}""",
            """{"name":"a","children":[[null]]}""",
            """{"name":"a","children":[[{"name":"b","children":[[null]]}]]}""",
            """{"name":"a","children":[null]}""",
            """{"name":"a","byKey":{"k":null}}""",
            """{"name":"a","byKey":{"k":[{"name":"d","children":[[null]]}]}}""",
        )
        case<Conv1>("Conv1 contentConverter(String->List<Int>) List<List<Int>>", """{"v":["1,2","3"]}""", """{"v":[null]}""", """{"v":["1",null]}""")
        case<Conv2>("Conv2 converter(String->List<List<Int>>) List<List<Int>>", """{"v":"1,2;3"}""", """{"v":null}""")
        case<Conv3>("Conv3 contentConverter(String->List<Int>) Map<String,List<Int>>", """{"v":{"a":"1,2"}}""", """{"v":{"a":null}}""")
        val ti = arrayOf(
            """{"v":[["java.util.ArrayList",[1]]]}""", """{"v":[["java.util.ArrayList",[null]]]}""", """{"v":[null]}""", """{"v":[[1]]}""",
        )
        case<TI1>("TI1 @JsonTypeInfo(CLASS) List<List<Int>>", *ti)
        case<TI2>("TI2 @JsonTypeInfo(CLASS) List<List<Int?>>", *ti)
        case<LL1>("LL1 LinkedList<List<Int>>", *l2)
        case<LL2>("LL2 LinkedList<List<Int?>>", *l2)
        case<LL3>("LL3 List<LinkedList<List<Int>>>", *l3)
        case<LL4>("LL4 LinkedList<Int>", *l1)
        whole<AnyP5>("AnyP5 @JsonAnySetter Map<String,List<Int>?>", *any)
        whole<AnyP6>("AnyP6 @JsonAnySetter Map<String,List<List<Int>>>", """{"a":[[1]]}""", """{"a":[null]}""", """{"a":[[null]]}""", """{"a":null}""")
        whole<AnyP7>("AnyP7 @JsonAnySetter Map<String,Map<String,Int?>>", """{"a":{"b":1}}""", """{"a":{"b":null}}""", """{"a":null}""")
        whole<Deleg3>("Deleg3 Map<String,List<Int>>", """{"a":[1]}""", """{"a":null}""", """{"a":[null]}""")
        case<Deep1>(
            "Deep1 Map<String,List<Array<Map<String,List<Int>>>>>",
            """{"v":{"a":[[{"b":[1]}]]}}""", """{"v":{"a":null}}""", """{"v":{"a":[null]}}""", """{"v":{"a":[[null]]}}""",
            """{"v":{"a":[[{"b":null}]]}}""", """{"v":{"a":[[{"b":[null]}]]}}""",
        )
        case<Deep2>("Deep2 List<List<List<Int>>?>", *l3)
        case<Deep3>("Deep3 List<List<List<Int>?>?>", *l3)
        case<Deep4>(
            "Deep4 List<List<List<List<Int?>>>>",
            """{"v":[[[[1]]]]}""", """{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""",
        )
        case<ABQ1>("ABQ1 ArrayBlockingQueue<List<Int>>", *l2)
        case<Jdk1>("Jdk1 TreeMap<String,List<Int>>", *ml)
        case<Jdk2>("Jdk2 LinkedHashSet<List<Int>>", *l2)
        case<Jdk3>("Jdk3 java.util.ArrayDeque<List<Int>>", *l2)
        case<Jdk4>("Jdk4 CopyOnWriteArrayList<List<Int?>>", *l2)
        case<Kt1>("Kt1 MutableSet<MutableList<Int>>", *l2)
        case<Kt2>("Kt2 MutableMap<String,MutableList<Int?>>", *ml)
        case<Kt3>("Kt3 Collection<Collection<Int>>", *l2)
        case<VC6>("VC6 List<WrapsList>", *l3)
        case<Bound1<Int>>("Bound1<Int> <T:Any> List<List<T>>", *l2)
        case<Outer3>(
            "Outer3 Map<String,List<Inner2(List<Int?>)>>",
            """{"inner":{"k":[{"v":[1,null]}]}}""", """{"inner":{"k":[null]}}""", """{"inner":{"k":null}}""",
        )

        // root values: no property is involved
        case<List<List<Int>>>("Root List<List<Int>>", """[[1]]""", """[null]""", """[[null]]""")
        case<Map<String, List<Int?>>>("Root Map<String,List<Int?>>", """{"a":[1]}""", """{"a":null}""", """{"a":[null]}""")
        case<Array<Array<Int>>>("Root Array<Array<Int>>", """[[1]]""", """[null]""", """[[null]]""")

        val file = File(System.getProperty("probe.out") ?: "target/probe.txt")
        file.parentFile?.mkdirs()
        file.writeText(out.toString())
        println("PROBE lines=" + out.lines().size + " -> " + file.absolutePath)
    }
}

var strictNullChecksForced: Boolean? = null

fun km(init: tools.jackson.module.kotlin.KotlinModule.Builder.() -> Unit = {}) = kotlinModule {
    init()
    if (strictNullChecksForced == false) disable(KotlinFeature.StrictNullChecks)
}
