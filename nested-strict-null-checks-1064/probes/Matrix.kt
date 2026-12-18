import com.fasterxml.jackson.annotation.*
import tools.jackson.core.*
import tools.jackson.databind.*
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.databind.cfg.MapperConfig
import tools.jackson.databind.deser.*
import tools.jackson.databind.deser.std.*
import tools.jackson.databind.exc.InvalidNullException
import tools.jackson.databind.introspect.*
import tools.jackson.databind.module.SimpleModule
import tools.jackson.databind.type.CollectionType
import tools.jackson.databind.util.StdConverter
import tools.jackson.module.kotlin.*
import java.util.LinkedList

data class NN(val v:List<List<Int>>)
data class NY(val v:List<List<Int?>>)
data class YN(val v:List<List<Int>?>)
data class YY(val v:List<List<Int?>?>)
data class Normal(val v:List<List<Int>>)
data class Unbounded<T>(val v:List<List<T>>)
data class Bound<T:Any>(val v:List<List<T>>)
class Tagged<Tag,E>:ArrayList<E>()
data class TagNY(val v:List<Tagged<Int,Int?>>)
data class TagNN(val v:List<Tagged<Int?,Int>>)
data class Deep(val v:List<List<Map<String,List<Int?>>>>)
class Delegate @JsonCreator(mode=JsonCreator.Mode.DELEGATING) constructor(val v:List<List<Int>>)
class AnyS(@param:JsonAnySetter val v:Map<String,List<List<Int>>>)
class AnyN(@param:JsonAnySetter val v:Map<String,List<Int?>>)
class Marker:StdDeserializer<List<Int>>(List::class.java){
 override fun deserialize(p:JsonParser,ctxt:DeserializationContext):List<Int>{p.skipChildren();return listOf(42)}
}
class Whole(private val seen:Boolean=false):StdDeserializer<List<List<Int>>>(List::class.java){
 override fun createContextual(ctxt:DeserializationContext,property:BeanProperty?)=Whole(property?.type?.contentType?.valueHandler!=null)
 override fun deserialize(p:JsonParser,ctxt:DeserializationContext):List<List<Int>>{p.skipChildren();return listOf(listOf(if(seen) 2 else 1))}
}
class M(val mode:String):JacksonModule(){
 var refinements=0
 override fun version()=Version.unknownVersion()
 override fun getModuleName()="M-"+mode
 override fun setupModule(c:SetupContext){
  val intro=object:NopAnnotationIntrospector(){
   override fun version()=Version.unknownVersion()
   override fun refineDeserializationType(config:MapperConfig<*>,a:Annotated,baseType:JavaType):JavaType{
    if(a is AnnotatedParameter && a.declaringClass==Normal::class.java){
      refinements++
      if(mode=="refine" && baseType.contentType.valueHandler==null)return baseType.withContentValueHandler(Marker())
    }
    return baseType
   }
   override fun findDeserializer(config:MapperConfig<*>,a:Annotated):Any?{
    if(a is AnnotatedParameter && a.declaringClass==Normal::class.java){
     if(mode=="ask")config.annotationIntrospector.refineDeserializationType(config,a,a.type)
     if(mode=="whole")return Whole::class.java
    }
    return null
   }
   override fun findContentDeserializer(config:MapperConfig<*>,a:Annotated):Any?{
    if(a is AnnotatedParameter && a.declaringClass==Normal::class.java){
     if(mode=="ask")config.annotationIntrospector.refineDeserializationType(config,a,a.type)
     if(mode=="content")return Marker::class.java
    }
    return null
   }
  }
  if(mode=="append")c.appendAnnotationIntrospector(intro) else c.insertAnnotationIntrospector(intro)
 }
}
class Leaf(val seen:String)
class LeafReader(private val seen:String=""):StdDeserializer<Leaf>(Leaf::class.java){
 override fun createContextual(ctxt:DeserializationContext,property:BeanProperty?)=LeafReader(property?.type?.rawClass?.simpleName?:"none")
 override fun deserialize(p:JsonParser,ctxt:DeserializationContext)=Leaf(seen)
}
data class L(val v:List<List<Leaf>>)
data class Linked(val v:LinkedList<List<Int>>)
var wraps=0
class W(d:ValueDeserializer<*>):DelegatingDeserializer(d){
 override fun newDelegatingInstance(newDelegatee:ValueDeserializer<*>)=W(newDelegatee)
 override fun deserialize(p:JsonParser,ctxt:DeserializationContext):Any?{wraps++;return super.deserialize(p,ctxt)}
}
class Wrap:ValueDeserializerModifier(){
 override fun modifyCollectionDeserializer(config:DeserializationConfig,type:CollectionType,beanDescRef:BeanDescription.Supplier,deserializer:ValueDeserializer<*>)=if(type.rawClass==LinkedList::class.java)W(deserializer) else deserializer
}
class ReadLink:StdDeserializer<LinkedList<*>>(LinkedList::class.java){
 override fun deserialize(p:JsonParser,ctxt:DeserializationContext):LinkedList<*>{p.skipChildren();return LinkedList(listOf(listOf(9)))}
}
class Csv:StdConverter<String,List<List<Int>>>(){
 override fun convert(value:String)=listOf(listOf(value.toInt()))
}
data class Converted(@param:JsonDeserialize(converter=Csv::class) val v:List<List<Int>>)
data class Direct(@param:JsonDeserialize(using=Whole::class) val v:List<List<Int>>)
data class As(@param:JsonDeserialize(`as`=LinkedList::class, contentAs=LinkedList::class) val v:List<List<Int>>)
data class Skip(@param:JsonSetter(contentNulls=Nulls.SKIP) val v:List<List<Int>>)
data class Rec(val v:List<List<Rec>> = emptyList())
data class Ref(val v: List<Map<String,Int>>)
data class U(val v:List<List<UInt>>)
fun main(){
 fun check(n:String,f:()->Any?){try{println(n+"="+f())}catch(e:Throwable){println(n+"="+if(e is InvalidNullException)"reject" else e.javaClass.simpleName)}}
 val valid="""{"v":[[1]]}"""
 val outer="""{"v":[null]}"""
 val inner="""{"v":[[null]]}"""
 val std=jsonMapper{addModule(kotlinModule())}
 for(mode in listOf("plain","noop","append","refine","content","whole","ask")){
  for(order in listOf("before","after")){
   if((mode=="plain" || mode=="append") && order=="after")continue
   val mo=M(mode)
   val m=jsonMapper{if(mode!="plain" && order=="before")addModule(mo);addModule(kotlinModule());if(order=="after")addModule(mo)}
   val tag=mode+"-"+order
   check(tag+"-normal"){m.readValue<Normal>(valid).v}
   check(tag+"-refine-count"){mo.refinements}
   for(c in listOf(NN::class.java,NY::class.java,YN::class.java,YY::class.java)){
     for((key,v) in listOf("inner" to inner,"outer" to outer,"valid" to valid))check(tag+"-"+c.simpleName+"-"+key){m.readValue(v,c); "ok"}
   }
   check(tag+"-any"){m.readValue<AnyS>("""{"key":[[null]]}""").v}
   check(tag+"-delegate"){m.readValue<Delegate>("[[null]]").v}
   check(tag+"-custom"){m.readValue<Direct>(valid).v}
   check(tag+"-converted"){m.readValue<Converted>("""{"v":"14"}""").v}
  }
 }
 check("T?"){std.readValue<Unbounded<Int?>>(inner).v}
 check("T:Any"){std.readValue<Bound<Int>>(inner).v}
 check("tag-nullable"){std.readValue<TagNY>(inner).v}
 check("tag-nonnull"){std.readValue<TagNN>(inner).v}
 check("deep"){std.readValue<Deep>("""{"v":[[{"k":[null]}]]}""").v}
 check("recursive"){std.readValue<Rec>("""{"v":[[{"v":[[{}]]}]]}""").v}
 check("recursive-bad"){std.readValue<Rec>("""{"v":[[{"v":[[null]]}]]}""").v}
 check("skip"){std.readValue<Skip>("""{"v":[null,[1]]}""").v}
 check("skip-leaf"){std.readValue<Skip>("""{"v":[null,[null]]}""").v}
 check("any-nullable"){std.readValue<AnyN>("""{"key":[null]}""").v}
 check("as"){val a=std.readValue<As>(valid).v; listOf(a.javaClass.simpleName,a.single().javaClass.simpleName,a)}
 check("as-leaf"){std.readValue<As>(inner).v}
 check("dup"){std.readValue<Ref>("""{"v":[{"k":null,"k":3}]}""").v}
 check("uint"){std.readValue<U>(inner).v}
 check("root"){std.readValue<List<List<Int>>>("[[null]]")}
 check("any"){std.readValue<Any>(inner)}
 check("off"){jsonMapper{addModule(kotlinModule{disable(KotlinFeature.StrictNullChecks)})}.readValue<NN>(inner).v}
 val mixed=jsonMapper{addModule(kotlinModule());addModule(SimpleModule().addDeserializer(Leaf::class.java,LeafReader()))}
 check("leaf"){mixed.readValue<L>(valid).v[0][0].seen}
 val r=jsonMapper{addModule(SimpleModule("wrap").setDeserializerModifier(Wrap()));addModule(kotlinModule());addModule(SimpleModule("whole").addDeserializer(LinkedList::class.java,ReadLink()))}
 check("wrappers"){r.readValue<Linked>(valid).v.toString()+" count="+wraps}
}
