import com.fasterxml.jackson.annotation.*
import tools.jackson.core.*
import tools.jackson.databind.*
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.databind.cfg.MapperConfig
import tools.jackson.databind.deser.*
import tools.jackson.databind.deser.jdk.CollectionDeserializer
import tools.jackson.databind.deser.std.*
import tools.jackson.databind.exc.InvalidNullException
import tools.jackson.databind.introspect.*
import tools.jackson.databind.module.SimpleModule
import tools.jackson.databind.type.*
import tools.jackson.module.kotlin.*

data class Plain(val v: List<List<Int>>)
data class Plain2(@param:JsonAlias("foo") val v:List<List<Int>>)
data class R(val v: List<List<Int>>)
data class AS(@param:JsonAnySetter val other: Map<String,List<List<Int>>>)
class Whole:StdDeserializer<List<List<Int>>>(List::class.java){
 override fun deserialize(p:JsonParser,ctxt:DeserializationContext):List<List<Int>>{p.skipChildren();return listOf(listOf(47))}
}
class Mark:StdDeserializer<List<Int>>(List::class.java){
 override fun deserialize(p:JsonParser,ctxt:DeserializationContext):List<Int>{p.skipChildren();return listOf(42)}
}
class Builder(val test:String):ValueDeserializerModifier(){
 override fun updateBuilder(config:DeserializationConfig,beanDescRef:BeanDescription.Supplier,builder:BeanDeserializerBuilder):BeanDeserializerBuilder{
  if(beanDescRef.beanClass==Plain::class.java){
   val prop=builder.findProperty(PropertyName.construct("v"))
   if((test=="v" && !prop.hasValueDeserializer()) || (test=="c" && prop.type.contentType.valueHandler==null))builder.addOrReplaceProperty(prop.withValueDeserializer(Whole()),true)
  }
  return builder
 }
 override fun modifyCollectionDeserializer(config:DeserializationConfig,type:CollectionType,beanDescRef:BeanDescription.Supplier,deserializer:ValueDeserializer<*>):ValueDeserializer<*>{
  if(test=="collection" && deserializer is CollectionDeserializer && type.contentType.isContainerType) return Whole()
  return deserializer
 }
}
class Content(val byRefine:Boolean):JacksonModule(){
 override fun version()=Version.unknownVersion()
 override fun getModuleName()="Content"
 override fun setupModule(c:SetupContext){
  c.appendAnnotationIntrospector(object:NopAnnotationIntrospector(){
   override fun version()=Version.unknownVersion()
   override fun findContentDeserializer(config:MapperConfig<*>,a:Annotated):Any?=
     if(!byRefine && a is AnnotatedParameter && a.declaringClass==AS::class.java)Whole::class.java else null
   override fun refineDeserializationType(config:MapperConfig<*>,a:Annotated,baseType:JavaType):JavaType=
    if(byRefine && a is AnnotatedParameter && a.declaringClass==AS::class.java)baseType.withContentValueHandler(Whole()) else baseType
  })
 }
}
class CustomL(val see:Boolean=false):StdDeserializer<List<*>>(List::class.java){
 override fun createContextual(ctxt:DeserializationContext,p:BeanProperty?)=CustomL(p?.type?.contentType?.valueHandler!=null)
 override fun deserialize(p:JsonParser,ctxt:DeserializationContext):List<*>{p.skipChildren();return listOf(listOf(if(see) 2 else 1))}
}
class Unknown:JacksonModule(){
 override fun version()=Version.unknownVersion()
 override fun getModuleName()="Unknown"
 override fun setupModule(c:SetupContext){
  c.addDeserializers(object:Deserializers.Base(){
   override fun hasDeserializerFor(config:DeserializationConfig,valueType:Class<*>)=false
   override fun findCollectionDeserializer(t:CollectionType,c:DeserializationConfig,b:BeanDescription.Supplier,td:tools.jackson.databind.jsontype.TypeDeserializer?,d:ValueDeserializer<*>?):ValueDeserializer<*>?=
    if(t.rawClass==List::class.java && t.contentType.isContainerType) CustomL() else null
  })
 }
}
data class Generic<T>(val v:List<List<T>>)
data class NN(val v:List<List<String>>)
data class Root(val v:List<List<Any?>>)
data class NY(val v:List<List<Int?>>)
data class Names(val a:List<List<Int>>, val b:List<List<Int?>>)
class Injected @JsonCreator(mode=JsonCreator.Mode.DELEGATING) constructor(@param:JacksonInject("label") val label:String, val v:List<List<Int>>)

class ForeignBuilder(b:BeanDeserializerBuilder):BeanDeserializerBuilder(b)
class Extension(val kind:String):ValueDeserializerModifier(){
 var creations=0
 override fun updateBuilder(config:DeserializationConfig,beanDescRef:BeanDescription.Supplier,builder:BeanDeserializerBuilder):BeanDeserializerBuilder {
  return if(kind=="foreign" && beanDescRef.beanClass==Plain::class.java) ForeignBuilder(builder) else builder
 }
 override fun modifyDeserializer(config:DeserializationConfig, beanDescRef:BeanDescription.Supplier, d:ValueDeserializer<*>):ValueDeserializer<*>{
   if(kind=="modify" && d is tools.jackson.databind.deser.bean.BeanDeserializerBase && beanDescRef.beanClass==Plain::class.java) {
     val prop=d.properties().asSequence().first{it.name=="v"}
     if(prop.type.contentType.valueHandler==null && !prop.hasValueDeserializer()) return object:StdDeserializer<Plain>(Plain::class.java){
      override fun deserialize(p:JsonParser,ctxt:DeserializationContext):Plain{p.skipChildren();return Plain(listOf(listOf(47)))}
     }
   }
   return d
 }
 override fun modifyCollectionDeserializer(config:DeserializationConfig,type:CollectionType,beanDescRef:BeanDescription.Supplier,deserializer:ValueDeserializer<*>):ValueDeserializer<*>{
  if(type.contentType.isContainerType){
   creations++
   if(kind=="factory" && type.contentType.valueHandler==null) return Whole()
  }
  return deserializer
 }
}
class Single @JsonCreator(mode=JsonCreator.Mode.DELEGATING) constructor(val v:List<List<Int>>)
fun main(){
 fun row(label:String, test:()->Any?){try{println(label+"="+test())}catch(t:Throwable){println(label+"="+t.javaClass.simpleName)}}
 for (first in listOf(true,false)){
  val ext=SimpleModule().setDeserializerModifier(Extension("factory"))
  val m=jsonMapper {if(first)addModule(ext);addModule(kotlinModule());if(!first)addModule(ext)}
  row("factory-any-$first"){m.readValue<AS>("""{"foo":[[1]]}""").other}
  row("factory-normal-$first"){m.readValue<Plain>("""{"v":[[1]]}""").v}
  row("factory-delegate-$first"){m.readValue<Single>("[[1]]").v}
 }
}
