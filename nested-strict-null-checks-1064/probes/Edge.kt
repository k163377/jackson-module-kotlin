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
fun main(){
 val ok="""{"v":[[1]]}"""
 fun row(label:String, test:()->Any?){try{println(label+"="+test())}catch(t:Throwable){println(label+"="+t.javaClass.simpleName)}}
 for(k in listOf("c","v","collection"))for(first in listOf(true,false)){
  val ext=SimpleModule().setDeserializerModifier(Builder(k))
  val m=jsonMapper {if(first)addModule(ext);addModule(kotlinModule());if(!first)addModule(ext)}
  row("modifier-$k-$first"){m.readValue<Plain>(ok).v}
 }
 for(byRefine in listOf(true,false)){
  val m=jsonMapper {addModule(kotlinModule());addModule(Content(byRefine))}
  row("any-custom-$byRefine"){m.readValue<AS>("""{"key":[[1]]}""").other}
 }
 val m=jsonMapper{addModule(kotlinModule())}
 row("alias"){m.readValue<Plain2>("""{"foo":[[null]]}""")}
 row("names"){m.readValue<Names>("""{"a":[[1]],"b":[[null]]}""")}
 row("unreported"){jsonMapper{addModule(kotlinModule());addModule(Unknown())}.readValue<Plain>(ok).v}
 row("inject"){jsonMapper{addModule(kotlinModule());injectableValues(InjectableValues.Std().addValue("label","hi"))}.readValue<Injected>("[[null]]").v}
 row("generic-null"){m.readValue<Generic<String?>>("""{"v":[[null]]}""")}
 row("generic-non-null"){m.readValue<Generic<String>>("""{"v":[[null]]}""")}
 row("root"){m.readValue<Any>("""{"key":[[null]]}""")}
 val skip=jsonMapper{addModule(kotlinModule());changeDefaultNullHandling{it.withContentNulls(Nulls.SKIP)}}
 row("root-skip"){skip.readValue<Any>("""{"key":[[null]]}""")}
 row("ny-skip"){skip.readValue<NY>("""{"v":[[null]]}""")}
 row("nn-skip"){skip.readValue<NN>("""{"v":[[null]]}""")}
}
