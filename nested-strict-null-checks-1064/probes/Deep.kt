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

import tools.jackson.databind.util.StdConverter
class FromNullable:StdConverter<JsonNode, List<Int>>() {
 override fun convert(input:JsonNode) = (0 until input.size()).map {if(input[it].isNull)47 else input[it].intValue()}
}
data class From(@param:JsonDeserialize(contentConverter=FromNullable::class) val v:List<List<Int>>)
class Outer:StdConverter<List<List<Int?>>,List<List<Int>>>() {
 override fun convert(input:List<List<Int?>>) = input.map{l->l.map{it?:47}}
}
data class O(@param:JsonDeserialize(converter=Outer::class) val v:List<List<Int>>)
data class NormalD(val v:List<java.util.LinkedList<List<Int>>>)
data class NormalN(val v:List<List<Int>>)
data class NormalA(@param:JsonAnySetter val v:Map<String,List<Int?>>)
data class RawN(@param:JsonTypeInfo(use=JsonTypeInfo.Id.CLASS) val v:List<List<Int?>>)
class DepM(val log: MutableList<String>):ValueDeserializerModifier(){
 override fun modifyCollectionDeserializer(config:DeserializationConfig,type:CollectionType,beanDescRef:BeanDescription.Supplier,deserializer:ValueDeserializer<*>):ValueDeserializer<*>{
  if(type.rawClass!=java.util.LinkedList::class.java) return deserializer
  return object: DelegatingDeserializer(deserializer) {
   override fun newDelegatingInstance(delegatee:ValueDeserializer<*>)=this
   override fun createContextual(ctxt:DeserializationContext, property:BeanProperty?):ValueDeserializer<*> {
    if(property!=null){
      val md=property.metadata
      log+=md.withNulls(md.valueNulls,Nulls.SKIP).contentNulls.toString()
    }
    if(log.lastOrNull()=="FAIL") return object : StdDeserializer<java.util.LinkedList<List<Int>>>(java.util.LinkedList::class.java){override fun deserialize(p:JsonParser, ctxt:DeserializationContext):java.util.LinkedList<List<Int>> {p.skipChildren();return java.util.LinkedList(listOf(listOf(42)))}}
    return ctxt.handleSecondaryContextualization(deserializer,property,ctxt.contextualType)
   }
  }
 }
}
fun main(){
 fun row(label:String, test:()->Any?){try{println(label+"="+test())}catch(t:Throwable){println(label+"="+t.javaClass.simpleName)}}
 val ok="""{"v":[[1]]}"""
 val nested="""{"v":[[null]]}"""
 val m=jsonMapper{addModule(kotlinModule())}
 row("conv"){m.readValue<From>(nested).v}
 row("whole-conv"){m.readValue<O>(nested).v}
 row("conv-ok"){m.readValue<From>(ok).v}
 row("default"){m.readValue<NormalN>(nested).v}
 row("any-leaf"){m.readValue<NormalA>("""{"key":[null]}""").v}
 row("any-outer"){m.readValue<NormalA>("""{"key":null}""").v}
 row("typeid"){m.readValue<RawN>("""{"v":[["java.util.ArrayList",[null]]]}""").v}
 val log=mutableListOf<String>()
 val w=jsonMapper{addModule(kotlinModule());addModule(SimpleModule().setDeserializerModifier(DepM(log)))}
 row("md-copy"){w.readValue<NormalD>("""{"v":[[[1]]]}""").v to log}
 row("off-conv"){jsonMapper{addModule(kotlinModule {disable(KotlinFeature.StrictNullChecks)})}.readValue<From>(nested).v}
}
