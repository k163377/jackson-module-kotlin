package tools.jackson.module.kotlin.probe2

import com.fasterxml.jackson.annotation.JsonFormat
import tools.jackson.core.JsonParser
import tools.jackson.core.JsonToken
import tools.jackson.core.Version
import tools.jackson.databind.BeanDescription
import tools.jackson.databind.BeanProperty
import tools.jackson.databind.DatabindException
import tools.jackson.databind.DeserializationConfig
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.JacksonModule
import tools.jackson.databind.KeyDeserializer
import tools.jackson.databind.ObjectMapper
import tools.jackson.databind.ValueDeserializer
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.databind.cfg.MapperConfig
import tools.jackson.databind.deser.ValueDeserializerModifier
import tools.jackson.databind.deser.std.DelegatingDeserializer
import tools.jackson.databind.deser.std.StdDeserializer
import tools.jackson.databind.introspect.Annotated
import tools.jackson.databind.introspect.NopAnnotationIntrospector
import tools.jackson.databind.type.ArrayType
import tools.jackson.databind.type.CollectionType
import tools.jackson.databind.type.MapType
import tools.jackson.module.kotlin.jacksonTypeRef
import tools.jackson.module.kotlin.jsonMapper
import tools.jackson.module.kotlin.kotlinModule
import java.io.File
import java.time.LocalDate
import kotlin.test.Test

/** Replaces whatever it is asked to read with a marker, so that it is visible whether it was used. */
class MarkerList : StdDeserializer<List<Int>>(List::class.java) {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): List<Int> {
        p.skipChildren()
        return listOf(-1)
    }
}

class MarkerInt : StdDeserializer<Int>(Int::class.java) {
    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Int {
        p.skipChildren()
        return -7
    }
}

@JsonDeserialize(contentUsing = MarkerList::class)
abstract class ContentUsingMixin

@Target(AnnotationTarget.VALUE_PARAMETER)
@Retention(AnnotationRetention.RUNTIME)
annotation class MarkContent

class MarkIntrospector : NopAnnotationIntrospector() {
    override fun version(): Version = Version.unknownVersion()
    override fun findContentDeserializer(config: MapperConfig<*>, a: Annotated): Any? =
        if (a.hasAnnotation(MarkContent::class.java)) MarkerList::class.java else null
}

class IntrospectorModule(private val append: Boolean) : JacksonModule() {
    override fun getModuleName(): String = "IntrospectorModule-$append"
    override fun version(): Version = Version.unknownVersion()
    override fun setupModule(context: SetupContext) {
        if (append) context.appendAnnotationIntrospector(MarkIntrospector()) else context.insertAnnotationIntrospector(MarkIntrospector())
    }
}

class Wrap(delegatee: ValueDeserializer<*>) : DelegatingDeserializer(delegatee) {
    override fun newDelegatingInstance(newDelegatee: ValueDeserializer<*>): ValueDeserializer<*> = Wrap(newDelegatee)
}

class WrappingModifier : ValueDeserializerModifier() {
    override fun modifyArrayDeserializer(
        config: DeserializationConfig, valueType: ArrayType, beanDescRef: BeanDescription.Supplier, deserializer: ValueDeserializer<*>,
    ): ValueDeserializer<*> = Wrap(deserializer)

    override fun modifyCollectionDeserializer(
        config: DeserializationConfig, type: CollectionType, beanDescRef: BeanDescription.Supplier, deserializer: ValueDeserializer<*>,
    ): ValueDeserializer<*> = Wrap(deserializer)

    override fun modifyMapDeserializer(
        config: DeserializationConfig, type: MapType, beanDescRef: BeanDescription.Supplier, deserializer: ValueDeserializer<*>,
    ): ValueDeserializer<*> = Wrap(deserializer)
}

class ModifierModule : JacksonModule() {
    override fun getModuleName(): String = "ModifierModule"
    override fun version(): Version = Version.unknownVersion()
    override fun setupModule(context: SetupContext) {
        context.addDeserializerModifier(WrappingModifier())
    }
}

/** Reports what a contextual deserializer of a leaf gets to see. */
@JsonDeserialize(using = SpyDeserializer::class)
data class Leaf(val seen: String)

class SpyDeserializer(private val seen: String = "not contextualized") : StdDeserializer<Leaf>(Leaf::class.java) {
    override fun createContextual(ctxt: DeserializationContext, property: BeanProperty?): ValueDeserializer<*> {
        val type = property?.type
        return SpyDeserializer(
            "name=${property?.name} type=${type?.rawClass?.simpleName} of ${type?.contentType?.rawClass?.simpleName}" +
                " contentNulls=${property?.metadata?.contentNulls} format=${property?.getAnnotation(JsonFormat::class.java)?.pattern}" +
                " member=${property?.member?.name} contextual=${ctxt.contextualType?.rawClass?.simpleName}"
        )
    }

    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Leaf {
        p.skipChildren()
        return Leaf(seen)
    }
}

/** A container whose own deserializer is specified on the class. Reports the content nulls it was contextualized with. */
@JsonDeserialize(using = RowDeserializer::class)
class Row : ArrayList<Int?>()

class RowDeserializer(private val marker: Int = 0) : StdDeserializer<Row>(Row::class.java) {
    override fun createContextual(ctxt: DeserializationContext, property: BeanProperty?): ValueDeserializer<*> =
        RowDeserializer(if (property == null) 100 else 200 + (property.metadata.contentNulls?.ordinal ?: 50))

    override fun deserialize(p: JsonParser, ctxt: DeserializationContext): Row {
        val row = Row()
        row.add(marker)
        while (p.nextToken() != JsonToken.END_ARRAY) {
            row.add(if (p.currentToken() == JsonToken.VALUE_NULL) null else p.intValue)
        }
        return row
    }
}

/** A container whose content deserializer is specified on the class. */
@JsonDeserialize(contentUsing = MarkerInt::class)
class Row2 : ArrayList<Int>()

@JsonDeserialize(contentUsing = MarkerList::class)
class Rows3 : ArrayList<List<Int>>()

class UpperKey : KeyDeserializer() {
    override fun deserializeKey(key: String, ctxt: DeserializationContext): Any = key.uppercase()
}

data class M1(val v: List<List<Int>>)
data class M2(val v: Map<String, List<List<Int>>>)
data class M3(val v: List<List<Int?>>)
class M4(val v: Array<List<Int>>)
data class M5(val v: List<Int>)
data class M6(val v: Collection<Set<Int>>)
data class LP1(@param:MarkContent val v: List<List<Int>>)
data class LP2(@param:MarkContent val v: List<List<Int?>>)
data class LP3(@param:MarkContent val v: Map<String, List<Int>>)
data class PRM1(@param:JsonDeserialize(contentUsing = MarkerList::class) val v: List<List<Int>>)
data class FLD1(@field:JsonDeserialize(contentUsing = MarkerList::class) val v: List<List<Int>>)
data class GET1(@get:JsonDeserialize(contentUsing = MarkerList::class) val v: List<List<Int>>)
data class BARE1(@JsonDeserialize(contentUsing = MarkerList::class) val v: List<List<Int>>)
data class S1(@param:JsonFormat(pattern = "P") val v: List<Leaf>)
data class S2(@param:JsonFormat(pattern = "P") val v: List<List<Leaf>>)
data class S3(@param:JsonFormat(pattern = "P") val v: List<List<Leaf?>>)
data class S4(@param:JsonFormat(pattern = "P") val v: Map<String, List<Leaf>>)
data class S5(@param:JsonFormat(pattern = "P") val v: List<List<List<Leaf>>>)
data class S6(@param:JsonFormat(pattern = "P") val v: List<Leaf?>)
data class S7(@param:JsonFormat(pattern = "P") val v: List<List<Leaf>?>)
data class DT1(@param:JsonFormat(pattern = "yyyy/MM/dd") val v: List<List<LocalDate>>)
data class DT2(@param:JsonFormat(pattern = "yyyy/MM/dd") val v: Map<String, List<LocalDate?>>)
data class K1(@param:JsonDeserialize(keyUsing = UpperKey::class) val v: Map<String, List<Int>>)
data class K2(@param:JsonDeserialize(keyUsing = UpperKey::class) val v: Map<String, Map<String, Int>>)
data class R1(val v: List<Row>)
data class R2(val v: List<Row2>)
data class R3(val v: List<List<Row2>>)
data class R4(val v: Rows3)
data class R5(val v: List<Rows3>)
data class R6(val v: Map<String, List<Row>>)

class TmpAdvProbe {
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
        "mixinList" to jsonMapper {
            addModule(km())
            addMixIn(List::class.java, ContentUsingMixin::class.java)
        },
        "mixinCollection" to jsonMapper {
            addModule(km())
            addMixIn(Collection::class.java, ContentUsingMixin::class.java)
        },
        "mixinArrayList" to jsonMapper {
            addModule(km())
            addMixIn(ArrayList::class.java, ContentUsingMixin::class.java)
        },
        "lowPriorityIntrospector" to jsonMapper {
            addModule(km())
            addModule(IntrospectorModule(append = true))
        },
        "highPriorityIntrospector" to jsonMapper {
            addModule(km())
            addModule(IntrospectorModule(append = false))
        },
        "wrappingModifier" to jsonMapper {
            addModule(km())
            addModule(ModifierModule())
        },
    )

    private fun describe(e: Throwable): String {
        val path = (e as? DatabindException)?.pathReference ?: ""
        return "!" + e.javaClass.simpleName + (if (path.isEmpty()) "" else " @ $path")
    }

    private inline fun <reified T> case(name: String, vararg inputs: String) {
        val ref = jacksonTypeRef<T>()
        for ((mapperName, mapper) in mappers) {
            for (json in inputs) {
                val result = try {
                    renderer.writeValueAsString(mapper.readValue(json, ref))
                } catch (e: Throwable) {
                    describe(e)
                }
                out.append(mapperName).append(" | ").append(name).append(" | ").append(json).append(" | - => ").append(result).append('\n')
            }
        }
    }

    @Test
    fun run() {
        val l2 = arrayOf("""{"v":[[1]]}""", """{"v":[[null]]}""", """{"v":[null]}""")
        val ml = arrayOf("""{"v":{"a":[1]}}""", """{"v":{"a":[null]}}""", """{"v":{"a":null}}""")
        case<M1>("M1 List<List<Int>>", *l2)
        case<M2>("M2 Map<String,List<List<Int>>>", """{"v":{"a":[[1]]}}""", """{"v":{"a":[[null]]}}""", """{"v":{"a":[null]}}""")
        case<M3>("M3 List<List<Int?>>", *l2)
        case<M4>("M4 Array<List<Int>>", *l2)
        case<M5>("M5 List<Int>", """{"v":[1]}""", """{"v":[null]}""")
        case<M6>("M6 Collection<Set<Int>>", *l2)
        case<LP1>("LP1 @MarkContent List<List<Int>>", *l2)
        case<LP2>("LP2 @MarkContent List<List<Int?>>", *l2)
        case<LP3>("LP3 @MarkContent Map<String,List<Int>>", *ml)
        case<PRM1>("PRM1 @param:contentUsing List<List<Int>>", *l2)
        case<FLD1>("FLD1 @field:contentUsing List<List<Int>>", *l2)
        case<GET1>("GET1 @get:contentUsing List<List<Int>>", *l2)
        case<BARE1>("BARE1 contentUsing List<List<Int>>", *l2)
        val leaf = arrayOf("""{"v":[[{}]]}""", """{"v":[[null]]}""")
        case<S1>("S1 @JsonFormat List<Leaf>", """{"v":[{}]}""", """{"v":[null]}""")
        case<S2>("S2 @JsonFormat List<List<Leaf>>", *leaf)
        case<S3>("S3 @JsonFormat List<List<Leaf?>>", *leaf)
        case<S4>("S4 @JsonFormat Map<String,List<Leaf>>", """{"v":{"a":[{}]}}""", """{"v":{"a":[null]}}""")
        case<S5>("S5 @JsonFormat List<List<List<Leaf>>>", """{"v":[[[{}]]]}""", """{"v":[[[null]]]}""")
        case<S6>("S6 @JsonFormat List<Leaf?>", """{"v":[{}]}""", """{"v":[null]}""")
        case<S7>("S7 @JsonFormat List<List<Leaf>?>", *leaf)
        case<DT1>("DT1 @JsonFormat List<List<LocalDate>>", """{"v":[["2024/01/02"]]}""", """{"v":[["2024-01-02"]]}""", """{"v":[[null]]}""")
        case<DT2>("DT2 @JsonFormat Map<String,List<LocalDate?>>", """{"v":{"a":["2024/01/02"]}}""", """{"v":{"a":[null]}}""")
        case<K1>("K1 keyUsing Map<String,List<Int>>", *ml)
        case<K2>("K2 keyUsing Map<String,Map<String,Int>>", """{"v":{"a":{"b":1}}}""", """{"v":{"a":{"b":null}}}""")
        case<R1>("R1 List<Row using>", *l2)
        case<R2>("R2 List<Row2 contentUsing>", *l2)
        case<R3>("R3 List<List<Row2 contentUsing>>", """{"v":[[[1]]]}""", """{"v":[[[null]]]}""", """{"v":[[null]]}""")
        case<R4>("R4 Rows3 contentUsing", *l2)
        case<R5>("R5 List<Rows3 contentUsing>", """{"v":[[[1]]]}""", """{"v":[[[null]]]}""", """{"v":[[null]]}""")
        case<R6>("R6 Map<String,List<Row using>>", """{"v":{"a":[[1]]}}""", """{"v":{"a":[[null]]}}""", """{"v":{"a":[null]}}""")

        // Contents with type ids are read through the type deserializer.
        val typed = jsonMapper {
            addModule(kotlinModule())
            activateDefaultTyping(
                tools.jackson.databind.jsontype.BasicPolymorphicTypeValidator.builder().allowIfBaseType(Any::class.java).build(),
                tools.jackson.databind.DefaultTyping.NON_FINAL,
            )
        }
        fun typedCase(name: String, value: Any, type: Class<*>) {
            val json = typed.writeValueAsString(value)
            for (input in listOf(json, json.replace("7", "null"))) {
                val result = try {
                    renderer.writeValueAsString(typed.readValue(input, type))
                } catch (e: Throwable) {
                    describe(e)
                }
                out.append("defaultTyping | ").append(name).append(" | ").append(input).append(" | - => ").append(result).append('\n')
            }
        }
        typedCase("M1 List<List<Int>>", M1(listOf(listOf(7))), M1::class.java)
        typedCase("M2 Map<String,List<List<Int>>>", M2(mapOf("a" to listOf(listOf(7)))), M2::class.java)
        typedCase("M3 List<List<Int?>>", M3(listOf(listOf(7))), M3::class.java)
        typedCase("M4 Array<List<Int>>", M4(arrayOf(listOf(7))), M4::class.java)
        typedCase("M5 List<Int>", M5(listOf(7)), M5::class.java)

        // Other data formats: the tokens come from a different parser.
        for (forced in listOf<Boolean?>(null, false)) {
            strictNullChecksForced = forced
            val suffix = if (forced == false) "/off" else ""
            val yaml = tools.jackson.dataformat.yaml.YAMLMapper.builder().addModule(km()).build()
            val xml = tools.jackson.dataformat.xml.XmlMapper.builder().addModule(km()).build()
            fun formatCase(mapperName: String, mapper: ObjectMapper, name: String, type: Class<*>, vararg inputs: String) {
                for (input in inputs) {
                    val result = try {
                        renderer.writeValueAsString(mapper.readValue(input, type))
                    } catch (e: Throwable) {
                        describe(e)
                    }
                    out.append(mapperName).append(suffix).append(" | ").append(name).append(" | ")
                        .append(input.replace("\n", "\n")).append(" | - => ").append(result).append('\n')
                }
            }
            formatCase("yaml", yaml, "M1 List<List<Int>>", M1::class.java, "v: [[1, 2]]", "v: [[1, ~]]", "v: [~]", "v:\n  - - 1\n    - null\n")
            formatCase("yaml", yaml, "M3 List<List<Int?>>", M3::class.java, "v: [[1, 2]]", "v: [[1, ~]]", "v: [~]")
            formatCase("yaml", yaml, "M2 Map<String,List<List<Int>>>", M2::class.java, "v: {a: [[1]]}", "v: {a: [[~]]}", "v: {a: [~]}")
            val xm1 = xml.writeValueAsString(XM1(mapOf("a" to listOf("x", "y"))))
            val xn1 = "<XN1><v><v>x</v><v>y</v></v><v><v>z</v></v></XN1>"
            val xa1 = xml.writeValueAsString(XA1(mapOf("a" to mapOf("b" to "x"))))
            formatCase("xml", xml, "XM1 Map<String,List<String>>", XM1::class.java, xm1, xm1.replace("<a>x</a>", "<a/>"), "<XM1><v><a/></v></XM1>", "<XM1><v/></XM1>")
            formatCase("xml", xml, "XN1 List<List<String>>", XN1::class.java, xn1, xn1.replace(">x<", "><"), "<XN1><v><v/></v></XN1>", "<XN1><v/></XN1>")
            formatCase("xml", xml, "XA1 Map<String,Map<String,String>>", XA1::class.java, xa1, xa1.replace("<b>x</b>", "<b/>"), "<XA1><v><a/></v></XA1>")
        }
        strictNullChecksForced = null

        val file = File(System.getProperty("probe.out") ?: "target/adv-probe.txt")
        file.parentFile?.mkdirs()
        file.writeText(out.toString())
        println("ADVPROBE lines=" + out.lines().size + " -> " + file.absolutePath)
    }
}

var strictNullChecksForced: Boolean? = null

fun km(init: tools.jackson.module.kotlin.KotlinModule.Builder.() -> Unit = {}) = kotlinModule {
    init()
    if (strictNullChecksForced == false) disable(tools.jackson.module.kotlin.KotlinFeature.StrictNullChecks)
}

data class XM1(val v: Map<String, List<String>>)
data class XN1(val v: List<List<String>>)
data class XA1(val v: Map<String, Map<String, String>>)
