package tools.jackson.module.kotlin.fuzz

import tools.jackson.core.type.TypeReference
import tools.jackson.databind.ObjectMapper
import tools.jackson.databind.exc.InvalidNullException
import tools.jackson.module.kotlin.KotlinFeature
import tools.jackson.module.kotlin.jacksonTypeRef
import tools.jackson.module.kotlin.jsonMapper
import tools.jackson.module.kotlin.kotlinModule
import java.io.File
import kotlin.test.Test

class Shape(val ref: TypeReference<*>, val type: String, val flags: String, val valid: String, val nulls: List<String>)

class F1(val v: List<Int>)
class F2(val v: List<Int?>)
class F3(val v: Set<Int>)
class F4(val v: Set<Int?>)
class F5(val v: Map<String, Int>)
class F6(val v: Map<String, Int?>)
class F7(val v: Array<Int>)
class F8(val v: Array<Int?>)
class F9(val v: List<List<Int>>)
class F10(val v: List<List<Int?>>)
class F11(val v: List<List<Int>?>)
class F12(val v: List<List<Int?>?>)
class F13(val v: List<Set<Int>>)
class F14(val v: List<Set<Int?>>)
class F15(val v: List<Set<Int>?>)
class F16(val v: List<Set<Int?>?>)
class F17(val v: List<Map<String, Int>>)
class F18(val v: List<Map<String, Int?>>)
class F19(val v: List<Map<String, Int>?>)
class F20(val v: List<Map<String, Int?>?>)
class F21(val v: List<Array<Int>>)
class F22(val v: List<Array<Int?>>)
class F23(val v: List<Array<Int>?>)
class F24(val v: List<Array<Int?>?>)
class F25(val v: Set<List<Int>>)
class F26(val v: Set<List<Int?>>)
class F27(val v: Set<List<Int>?>)
class F28(val v: Set<List<Int?>?>)
class F29(val v: Set<Set<Int>>)
class F30(val v: Set<Set<Int?>>)
class F31(val v: Set<Set<Int>?>)
class F32(val v: Set<Set<Int?>?>)
class F33(val v: Set<Map<String, Int>>)
class F34(val v: Set<Map<String, Int?>>)
class F35(val v: Set<Map<String, Int>?>)
class F36(val v: Set<Map<String, Int?>?>)
class F37(val v: Set<Array<Int>>)
class F38(val v: Set<Array<Int?>>)
class F39(val v: Set<Array<Int>?>)
class F40(val v: Set<Array<Int?>?>)
class F41(val v: Map<String, List<Int>>)
class F42(val v: Map<String, List<Int?>>)
class F43(val v: Map<String, List<Int>?>)
class F44(val v: Map<String, List<Int?>?>)
class F45(val v: Map<String, Set<Int>>)
class F46(val v: Map<String, Set<Int?>>)
class F47(val v: Map<String, Set<Int>?>)
class F48(val v: Map<String, Set<Int?>?>)
class F49(val v: Map<String, Map<String, Int>>)
class F50(val v: Map<String, Map<String, Int?>>)
class F51(val v: Map<String, Map<String, Int>?>)
class F52(val v: Map<String, Map<String, Int?>?>)
class F53(val v: Map<String, Array<Int>>)
class F54(val v: Map<String, Array<Int?>>)
class F55(val v: Map<String, Array<Int>?>)
class F56(val v: Map<String, Array<Int?>?>)
class F57(val v: Array<List<Int>>)
class F58(val v: Array<List<Int?>>)
class F59(val v: Array<List<Int>?>)
class F60(val v: Array<List<Int?>?>)
class F61(val v: Array<Set<Int>>)
class F62(val v: Array<Set<Int?>>)
class F63(val v: Array<Set<Int>?>)
class F64(val v: Array<Set<Int?>?>)
class F65(val v: Array<Map<String, Int>>)
class F66(val v: Array<Map<String, Int?>>)
class F67(val v: Array<Map<String, Int>?>)
class F68(val v: Array<Map<String, Int?>?>)
class F69(val v: Array<Array<Int>>)
class F70(val v: Array<Array<Int?>>)
class F71(val v: Array<Array<Int>?>)
class F72(val v: Array<Array<Int?>?>)
class F73(val v: List<List<List<Int>>>)
class F74(val v: List<List<List<Int?>>>)
class F75(val v: List<List<List<Int>?>>)
class F76(val v: List<List<List<Int?>?>>)
class F77(val v: List<List<List<Int>>?>)
class F78(val v: List<List<List<Int?>>?>)
class F79(val v: List<List<List<Int>?>?>)
class F80(val v: List<List<List<Int?>?>?>)
class F81(val v: List<List<Set<Int>>>)
class F82(val v: List<List<Set<Int?>>>)
class F83(val v: List<List<Set<Int>?>>)
class F84(val v: List<List<Set<Int?>?>>)
class F85(val v: List<List<Set<Int>>?>)
class F86(val v: List<List<Set<Int?>>?>)
class F87(val v: List<List<Set<Int>?>?>)
class F88(val v: List<List<Set<Int?>?>?>)
class F89(val v: List<List<Map<String, Int>>>)
class F90(val v: List<List<Map<String, Int?>>>)
class F91(val v: List<List<Map<String, Int>?>>)
class F92(val v: List<List<Map<String, Int?>?>>)
class F93(val v: List<List<Map<String, Int>>?>)
class F94(val v: List<List<Map<String, Int?>>?>)
class F95(val v: List<List<Map<String, Int>?>?>)
class F96(val v: List<List<Map<String, Int?>?>?>)
class F97(val v: List<List<Array<Int>>>)
class F98(val v: List<List<Array<Int?>>>)
class F99(val v: List<List<Array<Int>?>>)
class F100(val v: List<List<Array<Int?>?>>)
class F101(val v: List<List<Array<Int>>?>)
class F102(val v: List<List<Array<Int?>>?>)
class F103(val v: List<List<Array<Int>?>?>)
class F104(val v: List<List<Array<Int?>?>?>)
class F105(val v: List<Set<List<Int>>>)
class F106(val v: List<Set<List<Int?>>>)
class F107(val v: List<Set<List<Int>?>>)
class F108(val v: List<Set<List<Int?>?>>)
class F109(val v: List<Set<List<Int>>?>)
class F110(val v: List<Set<List<Int?>>?>)
class F111(val v: List<Set<List<Int>?>?>)
class F112(val v: List<Set<List<Int?>?>?>)
class F113(val v: List<Set<Set<Int>>>)
class F114(val v: List<Set<Set<Int?>>>)
class F115(val v: List<Set<Set<Int>?>>)
class F116(val v: List<Set<Set<Int?>?>>)
class F117(val v: List<Set<Set<Int>>?>)
class F118(val v: List<Set<Set<Int?>>?>)
class F119(val v: List<Set<Set<Int>?>?>)
class F120(val v: List<Set<Set<Int?>?>?>)
class F121(val v: List<Set<Map<String, Int>>>)
class F122(val v: List<Set<Map<String, Int?>>>)
class F123(val v: List<Set<Map<String, Int>?>>)
class F124(val v: List<Set<Map<String, Int?>?>>)
class F125(val v: List<Set<Map<String, Int>>?>)
class F126(val v: List<Set<Map<String, Int?>>?>)
class F127(val v: List<Set<Map<String, Int>?>?>)
class F128(val v: List<Set<Map<String, Int?>?>?>)
class F129(val v: List<Set<Array<Int>>>)
class F130(val v: List<Set<Array<Int?>>>)
class F131(val v: List<Set<Array<Int>?>>)
class F132(val v: List<Set<Array<Int?>?>>)
class F133(val v: List<Set<Array<Int>>?>)
class F134(val v: List<Set<Array<Int?>>?>)
class F135(val v: List<Set<Array<Int>?>?>)
class F136(val v: List<Set<Array<Int?>?>?>)
class F137(val v: List<Map<String, List<Int>>>)
class F138(val v: List<Map<String, List<Int?>>>)
class F139(val v: List<Map<String, List<Int>?>>)
class F140(val v: List<Map<String, List<Int?>?>>)
class F141(val v: List<Map<String, List<Int>>?>)
class F142(val v: List<Map<String, List<Int?>>?>)
class F143(val v: List<Map<String, List<Int>?>?>)
class F144(val v: List<Map<String, List<Int?>?>?>)
class F145(val v: List<Map<String, Set<Int>>>)
class F146(val v: List<Map<String, Set<Int?>>>)
class F147(val v: List<Map<String, Set<Int>?>>)
class F148(val v: List<Map<String, Set<Int?>?>>)
class F149(val v: List<Map<String, Set<Int>>?>)
class F150(val v: List<Map<String, Set<Int?>>?>)
class F151(val v: List<Map<String, Set<Int>?>?>)
class F152(val v: List<Map<String, Set<Int?>?>?>)
class F153(val v: List<Map<String, Map<String, Int>>>)
class F154(val v: List<Map<String, Map<String, Int?>>>)
class F155(val v: List<Map<String, Map<String, Int>?>>)
class F156(val v: List<Map<String, Map<String, Int?>?>>)
class F157(val v: List<Map<String, Map<String, Int>>?>)
class F158(val v: List<Map<String, Map<String, Int?>>?>)
class F159(val v: List<Map<String, Map<String, Int>?>?>)
class F160(val v: List<Map<String, Map<String, Int?>?>?>)
class F161(val v: List<Map<String, Array<Int>>>)
class F162(val v: List<Map<String, Array<Int?>>>)
class F163(val v: List<Map<String, Array<Int>?>>)
class F164(val v: List<Map<String, Array<Int?>?>>)
class F165(val v: List<Map<String, Array<Int>>?>)
class F166(val v: List<Map<String, Array<Int?>>?>)
class F167(val v: List<Map<String, Array<Int>?>?>)
class F168(val v: List<Map<String, Array<Int?>?>?>)
class F169(val v: List<Array<List<Int>>>)
class F170(val v: List<Array<List<Int?>>>)
class F171(val v: List<Array<List<Int>?>>)
class F172(val v: List<Array<List<Int?>?>>)
class F173(val v: List<Array<List<Int>>?>)
class F174(val v: List<Array<List<Int?>>?>)
class F175(val v: List<Array<List<Int>?>?>)
class F176(val v: List<Array<List<Int?>?>?>)
class F177(val v: List<Array<Set<Int>>>)
class F178(val v: List<Array<Set<Int?>>>)
class F179(val v: List<Array<Set<Int>?>>)
class F180(val v: List<Array<Set<Int?>?>>)
class F181(val v: List<Array<Set<Int>>?>)
class F182(val v: List<Array<Set<Int?>>?>)
class F183(val v: List<Array<Set<Int>?>?>)
class F184(val v: List<Array<Set<Int?>?>?>)
class F185(val v: List<Array<Map<String, Int>>>)
class F186(val v: List<Array<Map<String, Int?>>>)
class F187(val v: List<Array<Map<String, Int>?>>)
class F188(val v: List<Array<Map<String, Int?>?>>)
class F189(val v: List<Array<Map<String, Int>>?>)
class F190(val v: List<Array<Map<String, Int?>>?>)
class F191(val v: List<Array<Map<String, Int>?>?>)
class F192(val v: List<Array<Map<String, Int?>?>?>)
class F193(val v: List<Array<Array<Int>>>)
class F194(val v: List<Array<Array<Int?>>>)
class F195(val v: List<Array<Array<Int>?>>)
class F196(val v: List<Array<Array<Int?>?>>)
class F197(val v: List<Array<Array<Int>>?>)
class F198(val v: List<Array<Array<Int?>>?>)
class F199(val v: List<Array<Array<Int>?>?>)
class F200(val v: List<Array<Array<Int?>?>?>)
class F201(val v: Set<List<List<Int>>>)
class F202(val v: Set<List<List<Int?>>>)
class F203(val v: Set<List<List<Int>?>>)
class F204(val v: Set<List<List<Int?>?>>)
class F205(val v: Set<List<List<Int>>?>)
class F206(val v: Set<List<List<Int?>>?>)
class F207(val v: Set<List<List<Int>?>?>)
class F208(val v: Set<List<List<Int?>?>?>)
class F209(val v: Set<List<Set<Int>>>)
class F210(val v: Set<List<Set<Int?>>>)
class F211(val v: Set<List<Set<Int>?>>)
class F212(val v: Set<List<Set<Int?>?>>)
class F213(val v: Set<List<Set<Int>>?>)
class F214(val v: Set<List<Set<Int?>>?>)
class F215(val v: Set<List<Set<Int>?>?>)
class F216(val v: Set<List<Set<Int?>?>?>)
class F217(val v: Set<List<Map<String, Int>>>)
class F218(val v: Set<List<Map<String, Int?>>>)
class F219(val v: Set<List<Map<String, Int>?>>)
class F220(val v: Set<List<Map<String, Int?>?>>)
class F221(val v: Set<List<Map<String, Int>>?>)
class F222(val v: Set<List<Map<String, Int?>>?>)
class F223(val v: Set<List<Map<String, Int>?>?>)
class F224(val v: Set<List<Map<String, Int?>?>?>)
class F225(val v: Set<List<Array<Int>>>)
class F226(val v: Set<List<Array<Int?>>>)
class F227(val v: Set<List<Array<Int>?>>)
class F228(val v: Set<List<Array<Int?>?>>)
class F229(val v: Set<List<Array<Int>>?>)
class F230(val v: Set<List<Array<Int?>>?>)
class F231(val v: Set<List<Array<Int>?>?>)
class F232(val v: Set<List<Array<Int?>?>?>)
class F233(val v: Set<Set<List<Int>>>)
class F234(val v: Set<Set<List<Int?>>>)
class F235(val v: Set<Set<List<Int>?>>)
class F236(val v: Set<Set<List<Int?>?>>)
class F237(val v: Set<Set<List<Int>>?>)
class F238(val v: Set<Set<List<Int?>>?>)
class F239(val v: Set<Set<List<Int>?>?>)
class F240(val v: Set<Set<List<Int?>?>?>)
class F241(val v: Set<Set<Set<Int>>>)
class F242(val v: Set<Set<Set<Int?>>>)
class F243(val v: Set<Set<Set<Int>?>>)
class F244(val v: Set<Set<Set<Int?>?>>)
class F245(val v: Set<Set<Set<Int>>?>)
class F246(val v: Set<Set<Set<Int?>>?>)
class F247(val v: Set<Set<Set<Int>?>?>)
class F248(val v: Set<Set<Set<Int?>?>?>)
class F249(val v: Set<Set<Map<String, Int>>>)
class F250(val v: Set<Set<Map<String, Int?>>>)
class F251(val v: Set<Set<Map<String, Int>?>>)
class F252(val v: Set<Set<Map<String, Int?>?>>)
class F253(val v: Set<Set<Map<String, Int>>?>)
class F254(val v: Set<Set<Map<String, Int?>>?>)
class F255(val v: Set<Set<Map<String, Int>?>?>)
class F256(val v: Set<Set<Map<String, Int?>?>?>)
class F257(val v: Set<Set<Array<Int>>>)
class F258(val v: Set<Set<Array<Int?>>>)
class F259(val v: Set<Set<Array<Int>?>>)
class F260(val v: Set<Set<Array<Int?>?>>)
class F261(val v: Set<Set<Array<Int>>?>)
class F262(val v: Set<Set<Array<Int?>>?>)
class F263(val v: Set<Set<Array<Int>?>?>)
class F264(val v: Set<Set<Array<Int?>?>?>)
class F265(val v: Set<Map<String, List<Int>>>)
class F266(val v: Set<Map<String, List<Int?>>>)
class F267(val v: Set<Map<String, List<Int>?>>)
class F268(val v: Set<Map<String, List<Int?>?>>)
class F269(val v: Set<Map<String, List<Int>>?>)
class F270(val v: Set<Map<String, List<Int?>>?>)
class F271(val v: Set<Map<String, List<Int>?>?>)
class F272(val v: Set<Map<String, List<Int?>?>?>)
class F273(val v: Set<Map<String, Set<Int>>>)
class F274(val v: Set<Map<String, Set<Int?>>>)
class F275(val v: Set<Map<String, Set<Int>?>>)
class F276(val v: Set<Map<String, Set<Int?>?>>)
class F277(val v: Set<Map<String, Set<Int>>?>)
class F278(val v: Set<Map<String, Set<Int?>>?>)
class F279(val v: Set<Map<String, Set<Int>?>?>)
class F280(val v: Set<Map<String, Set<Int?>?>?>)
class F281(val v: Set<Map<String, Map<String, Int>>>)
class F282(val v: Set<Map<String, Map<String, Int?>>>)
class F283(val v: Set<Map<String, Map<String, Int>?>>)
class F284(val v: Set<Map<String, Map<String, Int?>?>>)
class F285(val v: Set<Map<String, Map<String, Int>>?>)
class F286(val v: Set<Map<String, Map<String, Int?>>?>)
class F287(val v: Set<Map<String, Map<String, Int>?>?>)
class F288(val v: Set<Map<String, Map<String, Int?>?>?>)
class F289(val v: Set<Map<String, Array<Int>>>)
class F290(val v: Set<Map<String, Array<Int?>>>)
class F291(val v: Set<Map<String, Array<Int>?>>)
class F292(val v: Set<Map<String, Array<Int?>?>>)
class F293(val v: Set<Map<String, Array<Int>>?>)
class F294(val v: Set<Map<String, Array<Int?>>?>)
class F295(val v: Set<Map<String, Array<Int>?>?>)
class F296(val v: Set<Map<String, Array<Int?>?>?>)
class F297(val v: Set<Array<List<Int>>>)
class F298(val v: Set<Array<List<Int?>>>)
class F299(val v: Set<Array<List<Int>?>>)
class F300(val v: Set<Array<List<Int?>?>>)
class F301(val v: Set<Array<List<Int>>?>)
class F302(val v: Set<Array<List<Int?>>?>)
class F303(val v: Set<Array<List<Int>?>?>)
class F304(val v: Set<Array<List<Int?>?>?>)
class F305(val v: Set<Array<Set<Int>>>)
class F306(val v: Set<Array<Set<Int?>>>)
class F307(val v: Set<Array<Set<Int>?>>)
class F308(val v: Set<Array<Set<Int?>?>>)
class F309(val v: Set<Array<Set<Int>>?>)
class F310(val v: Set<Array<Set<Int?>>?>)
class F311(val v: Set<Array<Set<Int>?>?>)
class F312(val v: Set<Array<Set<Int?>?>?>)
class F313(val v: Set<Array<Map<String, Int>>>)
class F314(val v: Set<Array<Map<String, Int?>>>)
class F315(val v: Set<Array<Map<String, Int>?>>)
class F316(val v: Set<Array<Map<String, Int?>?>>)
class F317(val v: Set<Array<Map<String, Int>>?>)
class F318(val v: Set<Array<Map<String, Int?>>?>)
class F319(val v: Set<Array<Map<String, Int>?>?>)
class F320(val v: Set<Array<Map<String, Int?>?>?>)
class F321(val v: Set<Array<Array<Int>>>)
class F322(val v: Set<Array<Array<Int?>>>)
class F323(val v: Set<Array<Array<Int>?>>)
class F324(val v: Set<Array<Array<Int?>?>>)
class F325(val v: Set<Array<Array<Int>>?>)
class F326(val v: Set<Array<Array<Int?>>?>)
class F327(val v: Set<Array<Array<Int>?>?>)
class F328(val v: Set<Array<Array<Int?>?>?>)
class F329(val v: Map<String, List<List<Int>>>)
class F330(val v: Map<String, List<List<Int?>>>)
class F331(val v: Map<String, List<List<Int>?>>)
class F332(val v: Map<String, List<List<Int?>?>>)
class F333(val v: Map<String, List<List<Int>>?>)
class F334(val v: Map<String, List<List<Int?>>?>)
class F335(val v: Map<String, List<List<Int>?>?>)
class F336(val v: Map<String, List<List<Int?>?>?>)
class F337(val v: Map<String, List<Set<Int>>>)
class F338(val v: Map<String, List<Set<Int?>>>)
class F339(val v: Map<String, List<Set<Int>?>>)
class F340(val v: Map<String, List<Set<Int?>?>>)
class F341(val v: Map<String, List<Set<Int>>?>)
class F342(val v: Map<String, List<Set<Int?>>?>)
class F343(val v: Map<String, List<Set<Int>?>?>)
class F344(val v: Map<String, List<Set<Int?>?>?>)
class F345(val v: Map<String, List<Map<String, Int>>>)
class F346(val v: Map<String, List<Map<String, Int?>>>)
class F347(val v: Map<String, List<Map<String, Int>?>>)
class F348(val v: Map<String, List<Map<String, Int?>?>>)
class F349(val v: Map<String, List<Map<String, Int>>?>)
class F350(val v: Map<String, List<Map<String, Int?>>?>)
class F351(val v: Map<String, List<Map<String, Int>?>?>)
class F352(val v: Map<String, List<Map<String, Int?>?>?>)
class F353(val v: Map<String, List<Array<Int>>>)
class F354(val v: Map<String, List<Array<Int?>>>)
class F355(val v: Map<String, List<Array<Int>?>>)
class F356(val v: Map<String, List<Array<Int?>?>>)
class F357(val v: Map<String, List<Array<Int>>?>)
class F358(val v: Map<String, List<Array<Int?>>?>)
class F359(val v: Map<String, List<Array<Int>?>?>)
class F360(val v: Map<String, List<Array<Int?>?>?>)
class F361(val v: Map<String, Set<List<Int>>>)
class F362(val v: Map<String, Set<List<Int?>>>)
class F363(val v: Map<String, Set<List<Int>?>>)
class F364(val v: Map<String, Set<List<Int?>?>>)
class F365(val v: Map<String, Set<List<Int>>?>)
class F366(val v: Map<String, Set<List<Int?>>?>)
class F367(val v: Map<String, Set<List<Int>?>?>)
class F368(val v: Map<String, Set<List<Int?>?>?>)
class F369(val v: Map<String, Set<Set<Int>>>)
class F370(val v: Map<String, Set<Set<Int?>>>)
class F371(val v: Map<String, Set<Set<Int>?>>)
class F372(val v: Map<String, Set<Set<Int?>?>>)
class F373(val v: Map<String, Set<Set<Int>>?>)
class F374(val v: Map<String, Set<Set<Int?>>?>)
class F375(val v: Map<String, Set<Set<Int>?>?>)
class F376(val v: Map<String, Set<Set<Int?>?>?>)
class F377(val v: Map<String, Set<Map<String, Int>>>)
class F378(val v: Map<String, Set<Map<String, Int?>>>)
class F379(val v: Map<String, Set<Map<String, Int>?>>)
class F380(val v: Map<String, Set<Map<String, Int?>?>>)
class F381(val v: Map<String, Set<Map<String, Int>>?>)
class F382(val v: Map<String, Set<Map<String, Int?>>?>)
class F383(val v: Map<String, Set<Map<String, Int>?>?>)
class F384(val v: Map<String, Set<Map<String, Int?>?>?>)
class F385(val v: Map<String, Set<Array<Int>>>)
class F386(val v: Map<String, Set<Array<Int?>>>)
class F387(val v: Map<String, Set<Array<Int>?>>)
class F388(val v: Map<String, Set<Array<Int?>?>>)
class F389(val v: Map<String, Set<Array<Int>>?>)
class F390(val v: Map<String, Set<Array<Int?>>?>)
class F391(val v: Map<String, Set<Array<Int>?>?>)
class F392(val v: Map<String, Set<Array<Int?>?>?>)
class F393(val v: Map<String, Map<String, List<Int>>>)
class F394(val v: Map<String, Map<String, List<Int?>>>)
class F395(val v: Map<String, Map<String, List<Int>?>>)
class F396(val v: Map<String, Map<String, List<Int?>?>>)
class F397(val v: Map<String, Map<String, List<Int>>?>)
class F398(val v: Map<String, Map<String, List<Int?>>?>)
class F399(val v: Map<String, Map<String, List<Int>?>?>)
class F400(val v: Map<String, Map<String, List<Int?>?>?>)
class F401(val v: Map<String, Map<String, Set<Int>>>)
class F402(val v: Map<String, Map<String, Set<Int?>>>)
class F403(val v: Map<String, Map<String, Set<Int>?>>)
class F404(val v: Map<String, Map<String, Set<Int?>?>>)
class F405(val v: Map<String, Map<String, Set<Int>>?>)
class F406(val v: Map<String, Map<String, Set<Int?>>?>)
class F407(val v: Map<String, Map<String, Set<Int>?>?>)
class F408(val v: Map<String, Map<String, Set<Int?>?>?>)
class F409(val v: Map<String, Map<String, Map<String, Int>>>)
class F410(val v: Map<String, Map<String, Map<String, Int?>>>)
class F411(val v: Map<String, Map<String, Map<String, Int>?>>)
class F412(val v: Map<String, Map<String, Map<String, Int?>?>>)
class F413(val v: Map<String, Map<String, Map<String, Int>>?>)
class F414(val v: Map<String, Map<String, Map<String, Int?>>?>)
class F415(val v: Map<String, Map<String, Map<String, Int>?>?>)
class F416(val v: Map<String, Map<String, Map<String, Int?>?>?>)
class F417(val v: Map<String, Map<String, Array<Int>>>)
class F418(val v: Map<String, Map<String, Array<Int?>>>)
class F419(val v: Map<String, Map<String, Array<Int>?>>)
class F420(val v: Map<String, Map<String, Array<Int?>?>>)
class F421(val v: Map<String, Map<String, Array<Int>>?>)
class F422(val v: Map<String, Map<String, Array<Int?>>?>)
class F423(val v: Map<String, Map<String, Array<Int>?>?>)
class F424(val v: Map<String, Map<String, Array<Int?>?>?>)
class F425(val v: Map<String, Array<List<Int>>>)
class F426(val v: Map<String, Array<List<Int?>>>)
class F427(val v: Map<String, Array<List<Int>?>>)
class F428(val v: Map<String, Array<List<Int?>?>>)
class F429(val v: Map<String, Array<List<Int>>?>)
class F430(val v: Map<String, Array<List<Int?>>?>)
class F431(val v: Map<String, Array<List<Int>?>?>)
class F432(val v: Map<String, Array<List<Int?>?>?>)
class F433(val v: Map<String, Array<Set<Int>>>)
class F434(val v: Map<String, Array<Set<Int?>>>)
class F435(val v: Map<String, Array<Set<Int>?>>)
class F436(val v: Map<String, Array<Set<Int?>?>>)
class F437(val v: Map<String, Array<Set<Int>>?>)
class F438(val v: Map<String, Array<Set<Int?>>?>)
class F439(val v: Map<String, Array<Set<Int>?>?>)
class F440(val v: Map<String, Array<Set<Int?>?>?>)
class F441(val v: Map<String, Array<Map<String, Int>>>)
class F442(val v: Map<String, Array<Map<String, Int?>>>)
class F443(val v: Map<String, Array<Map<String, Int>?>>)
class F444(val v: Map<String, Array<Map<String, Int?>?>>)
class F445(val v: Map<String, Array<Map<String, Int>>?>)
class F446(val v: Map<String, Array<Map<String, Int?>>?>)
class F447(val v: Map<String, Array<Map<String, Int>?>?>)
class F448(val v: Map<String, Array<Map<String, Int?>?>?>)
class F449(val v: Map<String, Array<Array<Int>>>)
class F450(val v: Map<String, Array<Array<Int?>>>)
class F451(val v: Map<String, Array<Array<Int>?>>)
class F452(val v: Map<String, Array<Array<Int?>?>>)
class F453(val v: Map<String, Array<Array<Int>>?>)
class F454(val v: Map<String, Array<Array<Int?>>?>)
class F455(val v: Map<String, Array<Array<Int>?>?>)
class F456(val v: Map<String, Array<Array<Int?>?>?>)
class F457(val v: Array<List<List<Int>>>)
class F458(val v: Array<List<List<Int?>>>)
class F459(val v: Array<List<List<Int>?>>)
class F460(val v: Array<List<List<Int?>?>>)
class F461(val v: Array<List<List<Int>>?>)
class F462(val v: Array<List<List<Int?>>?>)
class F463(val v: Array<List<List<Int>?>?>)
class F464(val v: Array<List<List<Int?>?>?>)
class F465(val v: Array<List<Set<Int>>>)
class F466(val v: Array<List<Set<Int?>>>)
class F467(val v: Array<List<Set<Int>?>>)
class F468(val v: Array<List<Set<Int?>?>>)
class F469(val v: Array<List<Set<Int>>?>)
class F470(val v: Array<List<Set<Int?>>?>)
class F471(val v: Array<List<Set<Int>?>?>)
class F472(val v: Array<List<Set<Int?>?>?>)
class F473(val v: Array<List<Map<String, Int>>>)
class F474(val v: Array<List<Map<String, Int?>>>)
class F475(val v: Array<List<Map<String, Int>?>>)
class F476(val v: Array<List<Map<String, Int?>?>>)
class F477(val v: Array<List<Map<String, Int>>?>)
class F478(val v: Array<List<Map<String, Int?>>?>)
class F479(val v: Array<List<Map<String, Int>?>?>)
class F480(val v: Array<List<Map<String, Int?>?>?>)
class F481(val v: Array<List<Array<Int>>>)
class F482(val v: Array<List<Array<Int?>>>)
class F483(val v: Array<List<Array<Int>?>>)
class F484(val v: Array<List<Array<Int?>?>>)
class F485(val v: Array<List<Array<Int>>?>)
class F486(val v: Array<List<Array<Int?>>?>)
class F487(val v: Array<List<Array<Int>?>?>)
class F488(val v: Array<List<Array<Int?>?>?>)
class F489(val v: Array<Set<List<Int>>>)
class F490(val v: Array<Set<List<Int?>>>)
class F491(val v: Array<Set<List<Int>?>>)
class F492(val v: Array<Set<List<Int?>?>>)
class F493(val v: Array<Set<List<Int>>?>)
class F494(val v: Array<Set<List<Int?>>?>)
class F495(val v: Array<Set<List<Int>?>?>)
class F496(val v: Array<Set<List<Int?>?>?>)
class F497(val v: Array<Set<Set<Int>>>)
class F498(val v: Array<Set<Set<Int?>>>)
class F499(val v: Array<Set<Set<Int>?>>)
class F500(val v: Array<Set<Set<Int?>?>>)
class F501(val v: Array<Set<Set<Int>>?>)
class F502(val v: Array<Set<Set<Int?>>?>)
class F503(val v: Array<Set<Set<Int>?>?>)
class F504(val v: Array<Set<Set<Int?>?>?>)
class F505(val v: Array<Set<Map<String, Int>>>)
class F506(val v: Array<Set<Map<String, Int?>>>)
class F507(val v: Array<Set<Map<String, Int>?>>)
class F508(val v: Array<Set<Map<String, Int?>?>>)
class F509(val v: Array<Set<Map<String, Int>>?>)
class F510(val v: Array<Set<Map<String, Int?>>?>)
class F511(val v: Array<Set<Map<String, Int>?>?>)
class F512(val v: Array<Set<Map<String, Int?>?>?>)
class F513(val v: Array<Set<Array<Int>>>)
class F514(val v: Array<Set<Array<Int?>>>)
class F515(val v: Array<Set<Array<Int>?>>)
class F516(val v: Array<Set<Array<Int?>?>>)
class F517(val v: Array<Set<Array<Int>>?>)
class F518(val v: Array<Set<Array<Int?>>?>)
class F519(val v: Array<Set<Array<Int>?>?>)
class F520(val v: Array<Set<Array<Int?>?>?>)
class F521(val v: Array<Map<String, List<Int>>>)
class F522(val v: Array<Map<String, List<Int?>>>)
class F523(val v: Array<Map<String, List<Int>?>>)
class F524(val v: Array<Map<String, List<Int?>?>>)
class F525(val v: Array<Map<String, List<Int>>?>)
class F526(val v: Array<Map<String, List<Int?>>?>)
class F527(val v: Array<Map<String, List<Int>?>?>)
class F528(val v: Array<Map<String, List<Int?>?>?>)
class F529(val v: Array<Map<String, Set<Int>>>)
class F530(val v: Array<Map<String, Set<Int?>>>)
class F531(val v: Array<Map<String, Set<Int>?>>)
class F532(val v: Array<Map<String, Set<Int?>?>>)
class F533(val v: Array<Map<String, Set<Int>>?>)
class F534(val v: Array<Map<String, Set<Int?>>?>)
class F535(val v: Array<Map<String, Set<Int>?>?>)
class F536(val v: Array<Map<String, Set<Int?>?>?>)
class F537(val v: Array<Map<String, Map<String, Int>>>)
class F538(val v: Array<Map<String, Map<String, Int?>>>)
class F539(val v: Array<Map<String, Map<String, Int>?>>)
class F540(val v: Array<Map<String, Map<String, Int?>?>>)
class F541(val v: Array<Map<String, Map<String, Int>>?>)
class F542(val v: Array<Map<String, Map<String, Int?>>?>)
class F543(val v: Array<Map<String, Map<String, Int>?>?>)
class F544(val v: Array<Map<String, Map<String, Int?>?>?>)
class F545(val v: Array<Map<String, Array<Int>>>)
class F546(val v: Array<Map<String, Array<Int?>>>)
class F547(val v: Array<Map<String, Array<Int>?>>)
class F548(val v: Array<Map<String, Array<Int?>?>>)
class F549(val v: Array<Map<String, Array<Int>>?>)
class F550(val v: Array<Map<String, Array<Int?>>?>)
class F551(val v: Array<Map<String, Array<Int>?>?>)
class F552(val v: Array<Map<String, Array<Int?>?>?>)
class F553(val v: Array<Array<List<Int>>>)
class F554(val v: Array<Array<List<Int?>>>)
class F555(val v: Array<Array<List<Int>?>>)
class F556(val v: Array<Array<List<Int?>?>>)
class F557(val v: Array<Array<List<Int>>?>)
class F558(val v: Array<Array<List<Int?>>?>)
class F559(val v: Array<Array<List<Int>?>?>)
class F560(val v: Array<Array<List<Int?>?>?>)
class F561(val v: Array<Array<Set<Int>>>)
class F562(val v: Array<Array<Set<Int?>>>)
class F563(val v: Array<Array<Set<Int>?>>)
class F564(val v: Array<Array<Set<Int?>?>>)
class F565(val v: Array<Array<Set<Int>>?>)
class F566(val v: Array<Array<Set<Int?>>?>)
class F567(val v: Array<Array<Set<Int>?>?>)
class F568(val v: Array<Array<Set<Int?>?>?>)
class F569(val v: Array<Array<Map<String, Int>>>)
class F570(val v: Array<Array<Map<String, Int?>>>)
class F571(val v: Array<Array<Map<String, Int>?>>)
class F572(val v: Array<Array<Map<String, Int?>?>>)
class F573(val v: Array<Array<Map<String, Int>>?>)
class F574(val v: Array<Array<Map<String, Int?>>?>)
class F575(val v: Array<Array<Map<String, Int>?>?>)
class F576(val v: Array<Array<Map<String, Int?>?>?>)
class F577(val v: Array<Array<Array<Int>>>)
class F578(val v: Array<Array<Array<Int?>>>)
class F579(val v: Array<Array<Array<Int>?>>)
class F580(val v: Array<Array<Array<Int?>?>>)
class F581(val v: Array<Array<Array<Int>>?>)
class F582(val v: Array<Array<Array<Int?>>?>)
class F583(val v: Array<Array<Array<Int>?>?>)
class F584(val v: Array<Array<Array<Int?>?>?>)
class F585(val v: List<List<List<List<Int>>>>)
class F586(val v: List<List<List<List<Int?>>>>)
class F587(val v: List<List<List<List<Int>?>>>)
class F588(val v: List<List<List<List<Int?>?>>>)
class F589(val v: List<List<List<List<Int>>?>>)
class F590(val v: List<List<List<List<Int?>>?>>)
class F591(val v: List<List<List<List<Int>?>?>>)
class F592(val v: List<List<List<List<Int?>?>?>>)
class F593(val v: List<List<List<List<Int>>>?>)
class F594(val v: List<List<List<List<Int?>>>?>)
class F595(val v: List<List<List<List<Int>?>>?>)
class F596(val v: List<List<List<List<Int?>?>>?>)
class F597(val v: List<List<List<List<Int>>?>?>)
class F598(val v: List<List<List<List<Int?>>?>?>)
class F599(val v: List<List<List<List<Int>?>?>?>)
class F600(val v: List<List<List<List<Int?>?>?>?>)
class F601(val v: List<List<List<Map<String, Int>>>>)
class F602(val v: List<List<List<Map<String, Int?>>>>)
class F603(val v: List<List<List<Map<String, Int>?>>>)
class F604(val v: List<List<List<Map<String, Int?>?>>>)
class F605(val v: List<List<List<Map<String, Int>>?>>)
class F606(val v: List<List<List<Map<String, Int?>>?>>)
class F607(val v: List<List<List<Map<String, Int>?>?>>)
class F608(val v: List<List<List<Map<String, Int?>?>?>>)
class F609(val v: List<List<List<Map<String, Int>>>?>)
class F610(val v: List<List<List<Map<String, Int?>>>?>)
class F611(val v: List<List<List<Map<String, Int>?>>?>)
class F612(val v: List<List<List<Map<String, Int?>?>>?>)
class F613(val v: List<List<List<Map<String, Int>>?>?>)
class F614(val v: List<List<List<Map<String, Int?>>?>?>)
class F615(val v: List<List<List<Map<String, Int>?>?>?>)
class F616(val v: List<List<List<Map<String, Int?>?>?>?>)
class F617(val v: List<List<Map<String, List<Int>>>>)
class F618(val v: List<List<Map<String, List<Int?>>>>)
class F619(val v: List<List<Map<String, List<Int>?>>>)
class F620(val v: List<List<Map<String, List<Int?>?>>>)
class F621(val v: List<List<Map<String, List<Int>>?>>)
class F622(val v: List<List<Map<String, List<Int?>>?>>)
class F623(val v: List<List<Map<String, List<Int>?>?>>)
class F624(val v: List<List<Map<String, List<Int?>?>?>>)
class F625(val v: List<List<Map<String, List<Int>>>?>)
class F626(val v: List<List<Map<String, List<Int?>>>?>)
class F627(val v: List<List<Map<String, List<Int>?>>?>)
class F628(val v: List<List<Map<String, List<Int?>?>>?>)
class F629(val v: List<List<Map<String, List<Int>>?>?>)
class F630(val v: List<List<Map<String, List<Int?>>?>?>)
class F631(val v: List<List<Map<String, List<Int>?>?>?>)
class F632(val v: List<List<Map<String, List<Int?>?>?>?>)
class F633(val v: List<List<Map<String, Map<String, Int>>>>)
class F634(val v: List<List<Map<String, Map<String, Int?>>>>)
class F635(val v: List<List<Map<String, Map<String, Int>?>>>)
class F636(val v: List<List<Map<String, Map<String, Int?>?>>>)
class F637(val v: List<List<Map<String, Map<String, Int>>?>>)
class F638(val v: List<List<Map<String, Map<String, Int?>>?>>)
class F639(val v: List<List<Map<String, Map<String, Int>?>?>>)
class F640(val v: List<List<Map<String, Map<String, Int?>?>?>>)
class F641(val v: List<List<Map<String, Map<String, Int>>>?>)
class F642(val v: List<List<Map<String, Map<String, Int?>>>?>)
class F643(val v: List<List<Map<String, Map<String, Int>?>>?>)
class F644(val v: List<List<Map<String, Map<String, Int?>?>>?>)
class F645(val v: List<List<Map<String, Map<String, Int>>?>?>)
class F646(val v: List<List<Map<String, Map<String, Int?>>?>?>)
class F647(val v: List<List<Map<String, Map<String, Int>?>?>?>)
class F648(val v: List<List<Map<String, Map<String, Int?>?>?>?>)
class F649(val v: List<Map<String, List<List<Int>>>>)
class F650(val v: List<Map<String, List<List<Int?>>>>)
class F651(val v: List<Map<String, List<List<Int>?>>>)
class F652(val v: List<Map<String, List<List<Int?>?>>>)
class F653(val v: List<Map<String, List<List<Int>>?>>)
class F654(val v: List<Map<String, List<List<Int?>>?>>)
class F655(val v: List<Map<String, List<List<Int>?>?>>)
class F656(val v: List<Map<String, List<List<Int?>?>?>>)
class F657(val v: List<Map<String, List<List<Int>>>?>)
class F658(val v: List<Map<String, List<List<Int?>>>?>)
class F659(val v: List<Map<String, List<List<Int>?>>?>)
class F660(val v: List<Map<String, List<List<Int?>?>>?>)
class F661(val v: List<Map<String, List<List<Int>>?>?>)
class F662(val v: List<Map<String, List<List<Int?>>?>?>)
class F663(val v: List<Map<String, List<List<Int>?>?>?>)
class F664(val v: List<Map<String, List<List<Int?>?>?>?>)
class F665(val v: List<Map<String, List<Map<String, Int>>>>)
class F666(val v: List<Map<String, List<Map<String, Int?>>>>)
class F667(val v: List<Map<String, List<Map<String, Int>?>>>)
class F668(val v: List<Map<String, List<Map<String, Int?>?>>>)
class F669(val v: List<Map<String, List<Map<String, Int>>?>>)
class F670(val v: List<Map<String, List<Map<String, Int?>>?>>)
class F671(val v: List<Map<String, List<Map<String, Int>?>?>>)
class F672(val v: List<Map<String, List<Map<String, Int?>?>?>>)
class F673(val v: List<Map<String, List<Map<String, Int>>>?>)
class F674(val v: List<Map<String, List<Map<String, Int?>>>?>)
class F675(val v: List<Map<String, List<Map<String, Int>?>>?>)
class F676(val v: List<Map<String, List<Map<String, Int?>?>>?>)
class F677(val v: List<Map<String, List<Map<String, Int>>?>?>)
class F678(val v: List<Map<String, List<Map<String, Int?>>?>?>)
class F679(val v: List<Map<String, List<Map<String, Int>?>?>?>)
class F680(val v: List<Map<String, List<Map<String, Int?>?>?>?>)
class F681(val v: List<Map<String, Map<String, List<Int>>>>)
class F682(val v: List<Map<String, Map<String, List<Int?>>>>)
class F683(val v: List<Map<String, Map<String, List<Int>?>>>)
class F684(val v: List<Map<String, Map<String, List<Int?>?>>>)
class F685(val v: List<Map<String, Map<String, List<Int>>?>>)
class F686(val v: List<Map<String, Map<String, List<Int?>>?>>)
class F687(val v: List<Map<String, Map<String, List<Int>?>?>>)
class F688(val v: List<Map<String, Map<String, List<Int?>?>?>>)
class F689(val v: List<Map<String, Map<String, List<Int>>>?>)
class F690(val v: List<Map<String, Map<String, List<Int?>>>?>)
class F691(val v: List<Map<String, Map<String, List<Int>?>>?>)
class F692(val v: List<Map<String, Map<String, List<Int?>?>>?>)
class F693(val v: List<Map<String, Map<String, List<Int>>?>?>)
class F694(val v: List<Map<String, Map<String, List<Int?>>?>?>)
class F695(val v: List<Map<String, Map<String, List<Int>?>?>?>)
class F696(val v: List<Map<String, Map<String, List<Int?>?>?>?>)
class F697(val v: List<Map<String, Map<String, Map<String, Int>>>>)
class F698(val v: List<Map<String, Map<String, Map<String, Int?>>>>)
class F699(val v: List<Map<String, Map<String, Map<String, Int>?>>>)
class F700(val v: List<Map<String, Map<String, Map<String, Int?>?>>>)
class F701(val v: List<Map<String, Map<String, Map<String, Int>>?>>)
class F702(val v: List<Map<String, Map<String, Map<String, Int?>>?>>)
class F703(val v: List<Map<String, Map<String, Map<String, Int>?>?>>)
class F704(val v: List<Map<String, Map<String, Map<String, Int?>?>?>>)
class F705(val v: List<Map<String, Map<String, Map<String, Int>>>?>)
class F706(val v: List<Map<String, Map<String, Map<String, Int?>>>?>)
class F707(val v: List<Map<String, Map<String, Map<String, Int>?>>?>)
class F708(val v: List<Map<String, Map<String, Map<String, Int?>?>>?>)
class F709(val v: List<Map<String, Map<String, Map<String, Int>>?>?>)
class F710(val v: List<Map<String, Map<String, Map<String, Int?>>?>?>)
class F711(val v: List<Map<String, Map<String, Map<String, Int>?>?>?>)
class F712(val v: List<Map<String, Map<String, Map<String, Int?>?>?>?>)
class F713(val v: Map<String, List<List<List<Int>>>>)
class F714(val v: Map<String, List<List<List<Int?>>>>)
class F715(val v: Map<String, List<List<List<Int>?>>>)
class F716(val v: Map<String, List<List<List<Int?>?>>>)
class F717(val v: Map<String, List<List<List<Int>>?>>)
class F718(val v: Map<String, List<List<List<Int?>>?>>)
class F719(val v: Map<String, List<List<List<Int>?>?>>)
class F720(val v: Map<String, List<List<List<Int?>?>?>>)
class F721(val v: Map<String, List<List<List<Int>>>?>)
class F722(val v: Map<String, List<List<List<Int?>>>?>)
class F723(val v: Map<String, List<List<List<Int>?>>?>)
class F724(val v: Map<String, List<List<List<Int?>?>>?>)
class F725(val v: Map<String, List<List<List<Int>>?>?>)
class F726(val v: Map<String, List<List<List<Int?>>?>?>)
class F727(val v: Map<String, List<List<List<Int>?>?>?>)
class F728(val v: Map<String, List<List<List<Int?>?>?>?>)
class F729(val v: Map<String, List<List<Map<String, Int>>>>)
class F730(val v: Map<String, List<List<Map<String, Int?>>>>)
class F731(val v: Map<String, List<List<Map<String, Int>?>>>)
class F732(val v: Map<String, List<List<Map<String, Int?>?>>>)
class F733(val v: Map<String, List<List<Map<String, Int>>?>>)
class F734(val v: Map<String, List<List<Map<String, Int?>>?>>)
class F735(val v: Map<String, List<List<Map<String, Int>?>?>>)
class F736(val v: Map<String, List<List<Map<String, Int?>?>?>>)
class F737(val v: Map<String, List<List<Map<String, Int>>>?>)
class F738(val v: Map<String, List<List<Map<String, Int?>>>?>)
class F739(val v: Map<String, List<List<Map<String, Int>?>>?>)
class F740(val v: Map<String, List<List<Map<String, Int?>?>>?>)
class F741(val v: Map<String, List<List<Map<String, Int>>?>?>)
class F742(val v: Map<String, List<List<Map<String, Int?>>?>?>)
class F743(val v: Map<String, List<List<Map<String, Int>?>?>?>)
class F744(val v: Map<String, List<List<Map<String, Int?>?>?>?>)
class F745(val v: Map<String, List<Map<String, List<Int>>>>)
class F746(val v: Map<String, List<Map<String, List<Int?>>>>)
class F747(val v: Map<String, List<Map<String, List<Int>?>>>)
class F748(val v: Map<String, List<Map<String, List<Int?>?>>>)
class F749(val v: Map<String, List<Map<String, List<Int>>?>>)
class F750(val v: Map<String, List<Map<String, List<Int?>>?>>)
class F751(val v: Map<String, List<Map<String, List<Int>?>?>>)
class F752(val v: Map<String, List<Map<String, List<Int?>?>?>>)
class F753(val v: Map<String, List<Map<String, List<Int>>>?>)
class F754(val v: Map<String, List<Map<String, List<Int?>>>?>)
class F755(val v: Map<String, List<Map<String, List<Int>?>>?>)
class F756(val v: Map<String, List<Map<String, List<Int?>?>>?>)
class F757(val v: Map<String, List<Map<String, List<Int>>?>?>)
class F758(val v: Map<String, List<Map<String, List<Int?>>?>?>)
class F759(val v: Map<String, List<Map<String, List<Int>?>?>?>)
class F760(val v: Map<String, List<Map<String, List<Int?>?>?>?>)
class F761(val v: Map<String, List<Map<String, Map<String, Int>>>>)
class F762(val v: Map<String, List<Map<String, Map<String, Int?>>>>)
class F763(val v: Map<String, List<Map<String, Map<String, Int>?>>>)
class F764(val v: Map<String, List<Map<String, Map<String, Int?>?>>>)
class F765(val v: Map<String, List<Map<String, Map<String, Int>>?>>)
class F766(val v: Map<String, List<Map<String, Map<String, Int?>>?>>)
class F767(val v: Map<String, List<Map<String, Map<String, Int>?>?>>)
class F768(val v: Map<String, List<Map<String, Map<String, Int?>?>?>>)
class F769(val v: Map<String, List<Map<String, Map<String, Int>>>?>)
class F770(val v: Map<String, List<Map<String, Map<String, Int?>>>?>)
class F771(val v: Map<String, List<Map<String, Map<String, Int>?>>?>)
class F772(val v: Map<String, List<Map<String, Map<String, Int?>?>>?>)
class F773(val v: Map<String, List<Map<String, Map<String, Int>>?>?>)
class F774(val v: Map<String, List<Map<String, Map<String, Int?>>?>?>)
class F775(val v: Map<String, List<Map<String, Map<String, Int>?>?>?>)
class F776(val v: Map<String, List<Map<String, Map<String, Int?>?>?>?>)
class F777(val v: Map<String, Map<String, List<List<Int>>>>)
class F778(val v: Map<String, Map<String, List<List<Int?>>>>)
class F779(val v: Map<String, Map<String, List<List<Int>?>>>)
class F780(val v: Map<String, Map<String, List<List<Int?>?>>>)
class F781(val v: Map<String, Map<String, List<List<Int>>?>>)
class F782(val v: Map<String, Map<String, List<List<Int?>>?>>)
class F783(val v: Map<String, Map<String, List<List<Int>?>?>>)
class F784(val v: Map<String, Map<String, List<List<Int?>?>?>>)
class F785(val v: Map<String, Map<String, List<List<Int>>>?>)
class F786(val v: Map<String, Map<String, List<List<Int?>>>?>)
class F787(val v: Map<String, Map<String, List<List<Int>?>>?>)
class F788(val v: Map<String, Map<String, List<List<Int?>?>>?>)
class F789(val v: Map<String, Map<String, List<List<Int>>?>?>)
class F790(val v: Map<String, Map<String, List<List<Int?>>?>?>)
class F791(val v: Map<String, Map<String, List<List<Int>?>?>?>)
class F792(val v: Map<String, Map<String, List<List<Int?>?>?>?>)
class F793(val v: Map<String, Map<String, List<Map<String, Int>>>>)
class F794(val v: Map<String, Map<String, List<Map<String, Int?>>>>)
class F795(val v: Map<String, Map<String, List<Map<String, Int>?>>>)
class F796(val v: Map<String, Map<String, List<Map<String, Int?>?>>>)
class F797(val v: Map<String, Map<String, List<Map<String, Int>>?>>)
class F798(val v: Map<String, Map<String, List<Map<String, Int?>>?>>)
class F799(val v: Map<String, Map<String, List<Map<String, Int>?>?>>)
class F800(val v: Map<String, Map<String, List<Map<String, Int?>?>?>>)
class F801(val v: Map<String, Map<String, List<Map<String, Int>>>?>)
class F802(val v: Map<String, Map<String, List<Map<String, Int?>>>?>)
class F803(val v: Map<String, Map<String, List<Map<String, Int>?>>?>)
class F804(val v: Map<String, Map<String, List<Map<String, Int?>?>>?>)
class F805(val v: Map<String, Map<String, List<Map<String, Int>>?>?>)
class F806(val v: Map<String, Map<String, List<Map<String, Int?>>?>?>)
class F807(val v: Map<String, Map<String, List<Map<String, Int>?>?>?>)
class F808(val v: Map<String, Map<String, List<Map<String, Int?>?>?>?>)
class F809(val v: Map<String, Map<String, Map<String, List<Int>>>>)
class F810(val v: Map<String, Map<String, Map<String, List<Int?>>>>)
class F811(val v: Map<String, Map<String, Map<String, List<Int>?>>>)
class F812(val v: Map<String, Map<String, Map<String, List<Int?>?>>>)
class F813(val v: Map<String, Map<String, Map<String, List<Int>>?>>)
class F814(val v: Map<String, Map<String, Map<String, List<Int?>>?>>)
class F815(val v: Map<String, Map<String, Map<String, List<Int>?>?>>)
class F816(val v: Map<String, Map<String, Map<String, List<Int?>?>?>>)
class F817(val v: Map<String, Map<String, Map<String, List<Int>>>?>)
class F818(val v: Map<String, Map<String, Map<String, List<Int?>>>?>)
class F819(val v: Map<String, Map<String, Map<String, List<Int>?>>?>)
class F820(val v: Map<String, Map<String, Map<String, List<Int?>?>>?>)
class F821(val v: Map<String, Map<String, Map<String, List<Int>>?>?>)
class F822(val v: Map<String, Map<String, Map<String, List<Int?>>?>?>)
class F823(val v: Map<String, Map<String, Map<String, List<Int>?>?>?>)
class F824(val v: Map<String, Map<String, Map<String, List<Int?>?>?>?>)
class F825(val v: Map<String, Map<String, Map<String, Map<String, Int>>>>)
class F826(val v: Map<String, Map<String, Map<String, Map<String, Int?>>>>)
class F827(val v: Map<String, Map<String, Map<String, Map<String, Int>?>>>)
class F828(val v: Map<String, Map<String, Map<String, Map<String, Int?>?>>>)
class F829(val v: Map<String, Map<String, Map<String, Map<String, Int>>?>>)
class F830(val v: Map<String, Map<String, Map<String, Map<String, Int?>>?>>)
class F831(val v: Map<String, Map<String, Map<String, Map<String, Int>?>?>>)
class F832(val v: Map<String, Map<String, Map<String, Map<String, Int?>?>?>>)
class F833(val v: Map<String, Map<String, Map<String, Map<String, Int>>>?>)
class F834(val v: Map<String, Map<String, Map<String, Map<String, Int?>>>?>)
class F835(val v: Map<String, Map<String, Map<String, Map<String, Int>?>>?>)
class F836(val v: Map<String, Map<String, Map<String, Map<String, Int?>?>>?>)
class F837(val v: Map<String, Map<String, Map<String, Map<String, Int>>?>?>)
class F838(val v: Map<String, Map<String, Map<String, Map<String, Int?>>?>?>)
class F839(val v: Map<String, Map<String, Map<String, Map<String, Int>?>?>?>)
class F840(val v: Map<String, Map<String, Map<String, Map<String, Int?>?>?>?>)

private fun shapes0(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F1>(), "List<Int>", "n", """{"v":[1]}""", listOf("""{"v":[null]}""")),
        Shape(jacksonTypeRef<F2>(), "List<Int?>", "q", """{"v":[1]}""", listOf("""{"v":[null]}""")),
        Shape(jacksonTypeRef<F3>(), "Set<Int>", "n", """{"v":[1]}""", listOf("""{"v":[null]}""")),
        Shape(jacksonTypeRef<F4>(), "Set<Int?>", "q", """{"v":[1]}""", listOf("""{"v":[null]}""")),
        Shape(jacksonTypeRef<F5>(), "Map<String, Int>", "n", """{"v":{"k":1}}""", listOf("""{"v":{"k":null}}""")),
        Shape(jacksonTypeRef<F6>(), "Map<String, Int?>", "q", """{"v":{"k":1}}""", listOf("""{"v":{"k":null}}""")),
        Shape(jacksonTypeRef<F7>(), "Array<Int>", "n", """{"v":[1]}""", listOf("""{"v":[null]}""")),
        Shape(jacksonTypeRef<F8>(), "Array<Int?>", "q", """{"v":[1]}""", listOf("""{"v":[null]}""")),
        Shape(jacksonTypeRef<F9>(), "List<List<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F10>(), "List<List<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F11>(), "List<List<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F12>(), "List<List<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F13>(), "List<Set<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F14>(), "List<Set<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F15>(), "List<Set<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F16>(), "List<Set<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F17>(), "List<Map<String, Int>>", "nn", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F18>(), "List<Map<String, Int?>>", "nq", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F19>(), "List<Map<String, Int>?>", "qn", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F20>(), "List<Map<String, Int?>?>", "qq", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F21>(), "List<Array<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F22>(), "List<Array<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F23>(), "List<Array<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F24>(), "List<Array<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F25>(), "Set<List<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F26>(), "Set<List<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F27>(), "Set<List<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F28>(), "Set<List<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F29>(), "Set<Set<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F30>(), "Set<Set<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F31>(), "Set<Set<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F32>(), "Set<Set<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F33>(), "Set<Map<String, Int>>", "nn", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F34>(), "Set<Map<String, Int?>>", "nq", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F35>(), "Set<Map<String, Int>?>", "qn", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F36>(), "Set<Map<String, Int?>?>", "qq", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F37>(), "Set<Array<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F38>(), "Set<Array<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F39>(), "Set<Array<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F40>(), "Set<Array<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
    )
private fun shapes1(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F41>(), "Map<String, List<Int>>", "nn", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F42>(), "Map<String, List<Int?>>", "nq", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F43>(), "Map<String, List<Int>?>", "qn", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F44>(), "Map<String, List<Int?>?>", "qq", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F45>(), "Map<String, Set<Int>>", "nn", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F46>(), "Map<String, Set<Int?>>", "nq", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F47>(), "Map<String, Set<Int>?>", "qn", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F48>(), "Map<String, Set<Int?>?>", "qq", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F49>(), "Map<String, Map<String, Int>>", "nn", """{"v":{"k":{"k":1}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""")),
        Shape(jacksonTypeRef<F50>(), "Map<String, Map<String, Int?>>", "nq", """{"v":{"k":{"k":1}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""")),
        Shape(jacksonTypeRef<F51>(), "Map<String, Map<String, Int>?>", "qn", """{"v":{"k":{"k":1}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""")),
        Shape(jacksonTypeRef<F52>(), "Map<String, Map<String, Int?>?>", "qq", """{"v":{"k":{"k":1}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""")),
        Shape(jacksonTypeRef<F53>(), "Map<String, Array<Int>>", "nn", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F54>(), "Map<String, Array<Int?>>", "nq", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F55>(), "Map<String, Array<Int>?>", "qn", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F56>(), "Map<String, Array<Int?>?>", "qq", """{"v":{"k":[1]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""")),
        Shape(jacksonTypeRef<F57>(), "Array<List<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F58>(), "Array<List<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F59>(), "Array<List<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F60>(), "Array<List<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F61>(), "Array<Set<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F62>(), "Array<Set<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F63>(), "Array<Set<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F64>(), "Array<Set<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F65>(), "Array<Map<String, Int>>", "nn", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F66>(), "Array<Map<String, Int?>>", "nq", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F67>(), "Array<Map<String, Int>?>", "qn", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F68>(), "Array<Map<String, Int?>?>", "qq", """{"v":[{"k":1}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""")),
        Shape(jacksonTypeRef<F69>(), "Array<Array<Int>>", "nn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F70>(), "Array<Array<Int?>>", "nq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F71>(), "Array<Array<Int>?>", "qn", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F72>(), "Array<Array<Int?>?>", "qq", """{"v":[[1]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""")),
        Shape(jacksonTypeRef<F73>(), "List<List<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F74>(), "List<List<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F75>(), "List<List<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F76>(), "List<List<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F77>(), "List<List<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F78>(), "List<List<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F79>(), "List<List<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F80>(), "List<List<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
    )
private fun shapes2(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F81>(), "List<List<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F82>(), "List<List<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F83>(), "List<List<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F84>(), "List<List<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F85>(), "List<List<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F86>(), "List<List<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F87>(), "List<List<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F88>(), "List<List<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F89>(), "List<List<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F90>(), "List<List<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F91>(), "List<List<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F92>(), "List<List<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F93>(), "List<List<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F94>(), "List<List<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F95>(), "List<List<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F96>(), "List<List<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F97>(), "List<List<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F98>(), "List<List<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F99>(), "List<List<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F100>(), "List<List<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F101>(), "List<List<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F102>(), "List<List<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F103>(), "List<List<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F104>(), "List<List<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F105>(), "List<Set<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F106>(), "List<Set<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F107>(), "List<Set<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F108>(), "List<Set<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F109>(), "List<Set<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F110>(), "List<Set<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F111>(), "List<Set<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F112>(), "List<Set<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F113>(), "List<Set<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F114>(), "List<Set<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F115>(), "List<Set<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F116>(), "List<Set<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F117>(), "List<Set<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F118>(), "List<Set<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F119>(), "List<Set<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F120>(), "List<Set<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
    )
private fun shapes3(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F121>(), "List<Set<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F122>(), "List<Set<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F123>(), "List<Set<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F124>(), "List<Set<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F125>(), "List<Set<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F126>(), "List<Set<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F127>(), "List<Set<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F128>(), "List<Set<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F129>(), "List<Set<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F130>(), "List<Set<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F131>(), "List<Set<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F132>(), "List<Set<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F133>(), "List<Set<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F134>(), "List<Set<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F135>(), "List<Set<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F136>(), "List<Set<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F137>(), "List<Map<String, List<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F138>(), "List<Map<String, List<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F139>(), "List<Map<String, List<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F140>(), "List<Map<String, List<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F141>(), "List<Map<String, List<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F142>(), "List<Map<String, List<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F143>(), "List<Map<String, List<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F144>(), "List<Map<String, List<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F145>(), "List<Map<String, Set<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F146>(), "List<Map<String, Set<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F147>(), "List<Map<String, Set<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F148>(), "List<Map<String, Set<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F149>(), "List<Map<String, Set<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F150>(), "List<Map<String, Set<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F151>(), "List<Map<String, Set<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F152>(), "List<Map<String, Set<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F153>(), "List<Map<String, Map<String, Int>>>", "nnn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F154>(), "List<Map<String, Map<String, Int?>>>", "nnq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F155>(), "List<Map<String, Map<String, Int>?>>", "nqn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F156>(), "List<Map<String, Map<String, Int?>?>>", "nqq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F157>(), "List<Map<String, Map<String, Int>>?>", "qnn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F158>(), "List<Map<String, Map<String, Int?>>?>", "qnq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F159>(), "List<Map<String, Map<String, Int>?>?>", "qqn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F160>(), "List<Map<String, Map<String, Int?>?>?>", "qqq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
    )
private fun shapes4(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F161>(), "List<Map<String, Array<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F162>(), "List<Map<String, Array<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F163>(), "List<Map<String, Array<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F164>(), "List<Map<String, Array<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F165>(), "List<Map<String, Array<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F166>(), "List<Map<String, Array<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F167>(), "List<Map<String, Array<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F168>(), "List<Map<String, Array<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F169>(), "List<Array<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F170>(), "List<Array<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F171>(), "List<Array<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F172>(), "List<Array<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F173>(), "List<Array<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F174>(), "List<Array<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F175>(), "List<Array<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F176>(), "List<Array<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F177>(), "List<Array<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F178>(), "List<Array<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F179>(), "List<Array<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F180>(), "List<Array<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F181>(), "List<Array<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F182>(), "List<Array<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F183>(), "List<Array<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F184>(), "List<Array<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F185>(), "List<Array<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F186>(), "List<Array<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F187>(), "List<Array<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F188>(), "List<Array<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F189>(), "List<Array<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F190>(), "List<Array<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F191>(), "List<Array<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F192>(), "List<Array<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F193>(), "List<Array<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F194>(), "List<Array<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F195>(), "List<Array<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F196>(), "List<Array<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F197>(), "List<Array<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F198>(), "List<Array<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F199>(), "List<Array<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F200>(), "List<Array<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
    )
private fun shapes5(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F201>(), "Set<List<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F202>(), "Set<List<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F203>(), "Set<List<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F204>(), "Set<List<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F205>(), "Set<List<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F206>(), "Set<List<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F207>(), "Set<List<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F208>(), "Set<List<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F209>(), "Set<List<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F210>(), "Set<List<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F211>(), "Set<List<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F212>(), "Set<List<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F213>(), "Set<List<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F214>(), "Set<List<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F215>(), "Set<List<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F216>(), "Set<List<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F217>(), "Set<List<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F218>(), "Set<List<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F219>(), "Set<List<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F220>(), "Set<List<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F221>(), "Set<List<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F222>(), "Set<List<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F223>(), "Set<List<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F224>(), "Set<List<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F225>(), "Set<List<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F226>(), "Set<List<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F227>(), "Set<List<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F228>(), "Set<List<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F229>(), "Set<List<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F230>(), "Set<List<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F231>(), "Set<List<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F232>(), "Set<List<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F233>(), "Set<Set<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F234>(), "Set<Set<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F235>(), "Set<Set<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F236>(), "Set<Set<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F237>(), "Set<Set<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F238>(), "Set<Set<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F239>(), "Set<Set<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F240>(), "Set<Set<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
    )
private fun shapes6(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F241>(), "Set<Set<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F242>(), "Set<Set<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F243>(), "Set<Set<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F244>(), "Set<Set<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F245>(), "Set<Set<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F246>(), "Set<Set<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F247>(), "Set<Set<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F248>(), "Set<Set<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F249>(), "Set<Set<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F250>(), "Set<Set<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F251>(), "Set<Set<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F252>(), "Set<Set<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F253>(), "Set<Set<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F254>(), "Set<Set<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F255>(), "Set<Set<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F256>(), "Set<Set<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F257>(), "Set<Set<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F258>(), "Set<Set<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F259>(), "Set<Set<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F260>(), "Set<Set<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F261>(), "Set<Set<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F262>(), "Set<Set<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F263>(), "Set<Set<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F264>(), "Set<Set<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F265>(), "Set<Map<String, List<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F266>(), "Set<Map<String, List<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F267>(), "Set<Map<String, List<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F268>(), "Set<Map<String, List<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F269>(), "Set<Map<String, List<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F270>(), "Set<Map<String, List<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F271>(), "Set<Map<String, List<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F272>(), "Set<Map<String, List<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F273>(), "Set<Map<String, Set<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F274>(), "Set<Map<String, Set<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F275>(), "Set<Map<String, Set<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F276>(), "Set<Map<String, Set<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F277>(), "Set<Map<String, Set<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F278>(), "Set<Map<String, Set<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F279>(), "Set<Map<String, Set<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F280>(), "Set<Map<String, Set<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
    )
private fun shapes7(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F281>(), "Set<Map<String, Map<String, Int>>>", "nnn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F282>(), "Set<Map<String, Map<String, Int?>>>", "nnq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F283>(), "Set<Map<String, Map<String, Int>?>>", "nqn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F284>(), "Set<Map<String, Map<String, Int?>?>>", "nqq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F285>(), "Set<Map<String, Map<String, Int>>?>", "qnn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F286>(), "Set<Map<String, Map<String, Int?>>?>", "qnq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F287>(), "Set<Map<String, Map<String, Int>?>?>", "qqn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F288>(), "Set<Map<String, Map<String, Int?>?>?>", "qqq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F289>(), "Set<Map<String, Array<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F290>(), "Set<Map<String, Array<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F291>(), "Set<Map<String, Array<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F292>(), "Set<Map<String, Array<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F293>(), "Set<Map<String, Array<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F294>(), "Set<Map<String, Array<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F295>(), "Set<Map<String, Array<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F296>(), "Set<Map<String, Array<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F297>(), "Set<Array<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F298>(), "Set<Array<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F299>(), "Set<Array<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F300>(), "Set<Array<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F301>(), "Set<Array<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F302>(), "Set<Array<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F303>(), "Set<Array<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F304>(), "Set<Array<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F305>(), "Set<Array<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F306>(), "Set<Array<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F307>(), "Set<Array<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F308>(), "Set<Array<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F309>(), "Set<Array<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F310>(), "Set<Array<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F311>(), "Set<Array<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F312>(), "Set<Array<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F313>(), "Set<Array<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F314>(), "Set<Array<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F315>(), "Set<Array<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F316>(), "Set<Array<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F317>(), "Set<Array<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F318>(), "Set<Array<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F319>(), "Set<Array<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F320>(), "Set<Array<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
    )
private fun shapes8(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F321>(), "Set<Array<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F322>(), "Set<Array<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F323>(), "Set<Array<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F324>(), "Set<Array<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F325>(), "Set<Array<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F326>(), "Set<Array<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F327>(), "Set<Array<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F328>(), "Set<Array<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F329>(), "Map<String, List<List<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F330>(), "Map<String, List<List<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F331>(), "Map<String, List<List<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F332>(), "Map<String, List<List<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F333>(), "Map<String, List<List<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F334>(), "Map<String, List<List<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F335>(), "Map<String, List<List<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F336>(), "Map<String, List<List<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F337>(), "Map<String, List<Set<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F338>(), "Map<String, List<Set<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F339>(), "Map<String, List<Set<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F340>(), "Map<String, List<Set<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F341>(), "Map<String, List<Set<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F342>(), "Map<String, List<Set<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F343>(), "Map<String, List<Set<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F344>(), "Map<String, List<Set<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F345>(), "Map<String, List<Map<String, Int>>>", "nnn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F346>(), "Map<String, List<Map<String, Int?>>>", "nnq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F347>(), "Map<String, List<Map<String, Int>?>>", "nqn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F348>(), "Map<String, List<Map<String, Int?>?>>", "nqq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F349>(), "Map<String, List<Map<String, Int>>?>", "qnn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F350>(), "Map<String, List<Map<String, Int?>>?>", "qnq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F351>(), "Map<String, List<Map<String, Int>?>?>", "qqn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F352>(), "Map<String, List<Map<String, Int?>?>?>", "qqq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F353>(), "Map<String, List<Array<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F354>(), "Map<String, List<Array<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F355>(), "Map<String, List<Array<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F356>(), "Map<String, List<Array<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F357>(), "Map<String, List<Array<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F358>(), "Map<String, List<Array<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F359>(), "Map<String, List<Array<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F360>(), "Map<String, List<Array<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
    )
private fun shapes9(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F361>(), "Map<String, Set<List<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F362>(), "Map<String, Set<List<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F363>(), "Map<String, Set<List<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F364>(), "Map<String, Set<List<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F365>(), "Map<String, Set<List<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F366>(), "Map<String, Set<List<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F367>(), "Map<String, Set<List<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F368>(), "Map<String, Set<List<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F369>(), "Map<String, Set<Set<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F370>(), "Map<String, Set<Set<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F371>(), "Map<String, Set<Set<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F372>(), "Map<String, Set<Set<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F373>(), "Map<String, Set<Set<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F374>(), "Map<String, Set<Set<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F375>(), "Map<String, Set<Set<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F376>(), "Map<String, Set<Set<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F377>(), "Map<String, Set<Map<String, Int>>>", "nnn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F378>(), "Map<String, Set<Map<String, Int?>>>", "nnq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F379>(), "Map<String, Set<Map<String, Int>?>>", "nqn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F380>(), "Map<String, Set<Map<String, Int?>?>>", "nqq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F381>(), "Map<String, Set<Map<String, Int>>?>", "qnn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F382>(), "Map<String, Set<Map<String, Int?>>?>", "qnq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F383>(), "Map<String, Set<Map<String, Int>?>?>", "qqn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F384>(), "Map<String, Set<Map<String, Int?>?>?>", "qqq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F385>(), "Map<String, Set<Array<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F386>(), "Map<String, Set<Array<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F387>(), "Map<String, Set<Array<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F388>(), "Map<String, Set<Array<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F389>(), "Map<String, Set<Array<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F390>(), "Map<String, Set<Array<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F391>(), "Map<String, Set<Array<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F392>(), "Map<String, Set<Array<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F393>(), "Map<String, Map<String, List<Int>>>", "nnn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F394>(), "Map<String, Map<String, List<Int?>>>", "nnq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F395>(), "Map<String, Map<String, List<Int>?>>", "nqn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F396>(), "Map<String, Map<String, List<Int?>?>>", "nqq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F397>(), "Map<String, Map<String, List<Int>>?>", "qnn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F398>(), "Map<String, Map<String, List<Int?>>?>", "qnq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F399>(), "Map<String, Map<String, List<Int>?>?>", "qqn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F400>(), "Map<String, Map<String, List<Int?>?>?>", "qqq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
    )
private fun shapes10(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F401>(), "Map<String, Map<String, Set<Int>>>", "nnn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F402>(), "Map<String, Map<String, Set<Int?>>>", "nnq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F403>(), "Map<String, Map<String, Set<Int>?>>", "nqn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F404>(), "Map<String, Map<String, Set<Int?>?>>", "nqq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F405>(), "Map<String, Map<String, Set<Int>>?>", "qnn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F406>(), "Map<String, Map<String, Set<Int?>>?>", "qnq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F407>(), "Map<String, Map<String, Set<Int>?>?>", "qqn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F408>(), "Map<String, Map<String, Set<Int?>?>?>", "qqq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F409>(), "Map<String, Map<String, Map<String, Int>>>", "nnn", """{"v":{"k":{"k":{"k":1}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""")),
        Shape(jacksonTypeRef<F410>(), "Map<String, Map<String, Map<String, Int?>>>", "nnq", """{"v":{"k":{"k":{"k":1}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""")),
        Shape(jacksonTypeRef<F411>(), "Map<String, Map<String, Map<String, Int>?>>", "nqn", """{"v":{"k":{"k":{"k":1}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""")),
        Shape(jacksonTypeRef<F412>(), "Map<String, Map<String, Map<String, Int?>?>>", "nqq", """{"v":{"k":{"k":{"k":1}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""")),
        Shape(jacksonTypeRef<F413>(), "Map<String, Map<String, Map<String, Int>>?>", "qnn", """{"v":{"k":{"k":{"k":1}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""")),
        Shape(jacksonTypeRef<F414>(), "Map<String, Map<String, Map<String, Int?>>?>", "qnq", """{"v":{"k":{"k":{"k":1}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""")),
        Shape(jacksonTypeRef<F415>(), "Map<String, Map<String, Map<String, Int>?>?>", "qqn", """{"v":{"k":{"k":{"k":1}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""")),
        Shape(jacksonTypeRef<F416>(), "Map<String, Map<String, Map<String, Int?>?>?>", "qqq", """{"v":{"k":{"k":{"k":1}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""")),
        Shape(jacksonTypeRef<F417>(), "Map<String, Map<String, Array<Int>>>", "nnn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F418>(), "Map<String, Map<String, Array<Int?>>>", "nnq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F419>(), "Map<String, Map<String, Array<Int>?>>", "nqn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F420>(), "Map<String, Map<String, Array<Int?>?>>", "nqq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F421>(), "Map<String, Map<String, Array<Int>>?>", "qnn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F422>(), "Map<String, Map<String, Array<Int?>>?>", "qnq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F423>(), "Map<String, Map<String, Array<Int>?>?>", "qqn", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F424>(), "Map<String, Map<String, Array<Int?>?>?>", "qqq", """{"v":{"k":{"k":[1]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""")),
        Shape(jacksonTypeRef<F425>(), "Map<String, Array<List<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F426>(), "Map<String, Array<List<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F427>(), "Map<String, Array<List<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F428>(), "Map<String, Array<List<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F429>(), "Map<String, Array<List<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F430>(), "Map<String, Array<List<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F431>(), "Map<String, Array<List<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F432>(), "Map<String, Array<List<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F433>(), "Map<String, Array<Set<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F434>(), "Map<String, Array<Set<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F435>(), "Map<String, Array<Set<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F436>(), "Map<String, Array<Set<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F437>(), "Map<String, Array<Set<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F438>(), "Map<String, Array<Set<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F439>(), "Map<String, Array<Set<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F440>(), "Map<String, Array<Set<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
    )
private fun shapes11(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F441>(), "Map<String, Array<Map<String, Int>>>", "nnn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F442>(), "Map<String, Array<Map<String, Int?>>>", "nnq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F443>(), "Map<String, Array<Map<String, Int>?>>", "nqn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F444>(), "Map<String, Array<Map<String, Int?>?>>", "nqq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F445>(), "Map<String, Array<Map<String, Int>>?>", "qnn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F446>(), "Map<String, Array<Map<String, Int?>>?>", "qnq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F447>(), "Map<String, Array<Map<String, Int>?>?>", "qqn", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F448>(), "Map<String, Array<Map<String, Int?>?>?>", "qqq", """{"v":{"k":[{"k":1}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""")),
        Shape(jacksonTypeRef<F449>(), "Map<String, Array<Array<Int>>>", "nnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F450>(), "Map<String, Array<Array<Int?>>>", "nnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F451>(), "Map<String, Array<Array<Int>?>>", "nqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F452>(), "Map<String, Array<Array<Int?>?>>", "nqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F453>(), "Map<String, Array<Array<Int>>?>", "qnn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F454>(), "Map<String, Array<Array<Int?>>?>", "qnq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F455>(), "Map<String, Array<Array<Int>?>?>", "qqn", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F456>(), "Map<String, Array<Array<Int?>?>?>", "qqq", """{"v":{"k":[[1]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""")),
        Shape(jacksonTypeRef<F457>(), "Array<List<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F458>(), "Array<List<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F459>(), "Array<List<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F460>(), "Array<List<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F461>(), "Array<List<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F462>(), "Array<List<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F463>(), "Array<List<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F464>(), "Array<List<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F465>(), "Array<List<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F466>(), "Array<List<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F467>(), "Array<List<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F468>(), "Array<List<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F469>(), "Array<List<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F470>(), "Array<List<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F471>(), "Array<List<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F472>(), "Array<List<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F473>(), "Array<List<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F474>(), "Array<List<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F475>(), "Array<List<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F476>(), "Array<List<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F477>(), "Array<List<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F478>(), "Array<List<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F479>(), "Array<List<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F480>(), "Array<List<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
    )
private fun shapes12(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F481>(), "Array<List<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F482>(), "Array<List<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F483>(), "Array<List<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F484>(), "Array<List<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F485>(), "Array<List<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F486>(), "Array<List<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F487>(), "Array<List<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F488>(), "Array<List<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F489>(), "Array<Set<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F490>(), "Array<Set<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F491>(), "Array<Set<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F492>(), "Array<Set<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F493>(), "Array<Set<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F494>(), "Array<Set<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F495>(), "Array<Set<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F496>(), "Array<Set<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F497>(), "Array<Set<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F498>(), "Array<Set<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F499>(), "Array<Set<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F500>(), "Array<Set<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F501>(), "Array<Set<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F502>(), "Array<Set<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F503>(), "Array<Set<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F504>(), "Array<Set<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F505>(), "Array<Set<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F506>(), "Array<Set<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F507>(), "Array<Set<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F508>(), "Array<Set<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F509>(), "Array<Set<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F510>(), "Array<Set<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F511>(), "Array<Set<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F512>(), "Array<Set<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F513>(), "Array<Set<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F514>(), "Array<Set<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F515>(), "Array<Set<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F516>(), "Array<Set<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F517>(), "Array<Set<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F518>(), "Array<Set<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F519>(), "Array<Set<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F520>(), "Array<Set<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
    )
private fun shapes13(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F521>(), "Array<Map<String, List<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F522>(), "Array<Map<String, List<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F523>(), "Array<Map<String, List<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F524>(), "Array<Map<String, List<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F525>(), "Array<Map<String, List<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F526>(), "Array<Map<String, List<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F527>(), "Array<Map<String, List<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F528>(), "Array<Map<String, List<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F529>(), "Array<Map<String, Set<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F530>(), "Array<Map<String, Set<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F531>(), "Array<Map<String, Set<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F532>(), "Array<Map<String, Set<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F533>(), "Array<Map<String, Set<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F534>(), "Array<Map<String, Set<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F535>(), "Array<Map<String, Set<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F536>(), "Array<Map<String, Set<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F537>(), "Array<Map<String, Map<String, Int>>>", "nnn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F538>(), "Array<Map<String, Map<String, Int?>>>", "nnq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F539>(), "Array<Map<String, Map<String, Int>?>>", "nqn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F540>(), "Array<Map<String, Map<String, Int?>?>>", "nqq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F541>(), "Array<Map<String, Map<String, Int>>?>", "qnn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F542>(), "Array<Map<String, Map<String, Int?>>?>", "qnq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F543>(), "Array<Map<String, Map<String, Int>?>?>", "qqn", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F544>(), "Array<Map<String, Map<String, Int?>?>?>", "qqq", """{"v":[{"k":{"k":1}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""")),
        Shape(jacksonTypeRef<F545>(), "Array<Map<String, Array<Int>>>", "nnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F546>(), "Array<Map<String, Array<Int?>>>", "nnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F547>(), "Array<Map<String, Array<Int>?>>", "nqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F548>(), "Array<Map<String, Array<Int?>?>>", "nqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F549>(), "Array<Map<String, Array<Int>>?>", "qnn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F550>(), "Array<Map<String, Array<Int?>>?>", "qnq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F551>(), "Array<Map<String, Array<Int>?>?>", "qqn", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F552>(), "Array<Map<String, Array<Int?>?>?>", "qqq", """{"v":[{"k":[1]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""")),
        Shape(jacksonTypeRef<F553>(), "Array<Array<List<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F554>(), "Array<Array<List<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F555>(), "Array<Array<List<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F556>(), "Array<Array<List<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F557>(), "Array<Array<List<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F558>(), "Array<Array<List<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F559>(), "Array<Array<List<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F560>(), "Array<Array<List<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
    )
private fun shapes14(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F561>(), "Array<Array<Set<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F562>(), "Array<Array<Set<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F563>(), "Array<Array<Set<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F564>(), "Array<Array<Set<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F565>(), "Array<Array<Set<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F566>(), "Array<Array<Set<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F567>(), "Array<Array<Set<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F568>(), "Array<Array<Set<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F569>(), "Array<Array<Map<String, Int>>>", "nnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F570>(), "Array<Array<Map<String, Int?>>>", "nnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F571>(), "Array<Array<Map<String, Int>?>>", "nqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F572>(), "Array<Array<Map<String, Int?>?>>", "nqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F573>(), "Array<Array<Map<String, Int>>?>", "qnn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F574>(), "Array<Array<Map<String, Int?>>?>", "qnq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F575>(), "Array<Array<Map<String, Int>?>?>", "qqn", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F576>(), "Array<Array<Map<String, Int?>?>?>", "qqq", """{"v":[[{"k":1}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""")),
        Shape(jacksonTypeRef<F577>(), "Array<Array<Array<Int>>>", "nnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F578>(), "Array<Array<Array<Int?>>>", "nnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F579>(), "Array<Array<Array<Int>?>>", "nqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F580>(), "Array<Array<Array<Int?>?>>", "nqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F581>(), "Array<Array<Array<Int>>?>", "qnn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F582>(), "Array<Array<Array<Int?>>?>", "qnq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F583>(), "Array<Array<Array<Int>?>?>", "qqn", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F584>(), "Array<Array<Array<Int?>?>?>", "qqq", """{"v":[[[1]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""")),
        Shape(jacksonTypeRef<F585>(), "List<List<List<List<Int>>>>", "nnnn", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F586>(), "List<List<List<List<Int?>>>>", "nnnq", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F587>(), "List<List<List<List<Int>?>>>", "nnqn", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F588>(), "List<List<List<List<Int?>?>>>", "nnqq", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F589>(), "List<List<List<List<Int>>?>>", "nqnn", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F590>(), "List<List<List<List<Int?>>?>>", "nqnq", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F591>(), "List<List<List<List<Int>?>?>>", "nqqn", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F592>(), "List<List<List<List<Int?>?>?>>", "nqqq", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F593>(), "List<List<List<List<Int>>>?>", "qnnn", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F594>(), "List<List<List<List<Int?>>>?>", "qnnq", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F595>(), "List<List<List<List<Int>?>>?>", "qnqn", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F596>(), "List<List<List<List<Int?>?>>?>", "qnqq", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F597>(), "List<List<List<List<Int>>?>?>", "qqnn", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F598>(), "List<List<List<List<Int?>>?>?>", "qqnq", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F599>(), "List<List<List<List<Int>?>?>?>", "qqqn", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
        Shape(jacksonTypeRef<F600>(), "List<List<List<List<Int?>?>?>?>", "qqqq", """{"v":[[[[1]]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[[null]]]]}""")),
    )
private fun shapes15(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F601>(), "List<List<List<Map<String, Int>>>>", "nnnn", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F602>(), "List<List<List<Map<String, Int?>>>>", "nnnq", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F603>(), "List<List<List<Map<String, Int>?>>>", "nnqn", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F604>(), "List<List<List<Map<String, Int?>?>>>", "nnqq", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F605>(), "List<List<List<Map<String, Int>>?>>", "nqnn", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F606>(), "List<List<List<Map<String, Int?>>?>>", "nqnq", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F607>(), "List<List<List<Map<String, Int>?>?>>", "nqqn", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F608>(), "List<List<List<Map<String, Int?>?>?>>", "nqqq", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F609>(), "List<List<List<Map<String, Int>>>?>", "qnnn", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F610>(), "List<List<List<Map<String, Int?>>>?>", "qnnq", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F611>(), "List<List<List<Map<String, Int>?>>?>", "qnqn", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F612>(), "List<List<List<Map<String, Int?>?>>?>", "qnqq", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F613>(), "List<List<List<Map<String, Int>>?>?>", "qqnn", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F614>(), "List<List<List<Map<String, Int?>>?>?>", "qqnq", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F615>(), "List<List<List<Map<String, Int>?>?>?>", "qqqn", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F616>(), "List<List<List<Map<String, Int?>?>?>?>", "qqqq", """{"v":[[[{"k":1}]]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[[null]]]}""", """{"v":[[[{"k":null}]]]}""")),
        Shape(jacksonTypeRef<F617>(), "List<List<Map<String, List<Int>>>>", "nnnn", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F618>(), "List<List<Map<String, List<Int?>>>>", "nnnq", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F619>(), "List<List<Map<String, List<Int>?>>>", "nnqn", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F620>(), "List<List<Map<String, List<Int?>?>>>", "nnqq", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F621>(), "List<List<Map<String, List<Int>>?>>", "nqnn", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F622>(), "List<List<Map<String, List<Int?>>?>>", "nqnq", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F623>(), "List<List<Map<String, List<Int>?>?>>", "nqqn", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F624>(), "List<List<Map<String, List<Int?>?>?>>", "nqqq", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F625>(), "List<List<Map<String, List<Int>>>?>", "qnnn", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F626>(), "List<List<Map<String, List<Int?>>>?>", "qnnq", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F627>(), "List<List<Map<String, List<Int>?>>?>", "qnqn", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F628>(), "List<List<Map<String, List<Int?>?>>?>", "qnqq", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F629>(), "List<List<Map<String, List<Int>>?>?>", "qqnn", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F630>(), "List<List<Map<String, List<Int?>>?>?>", "qqnq", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F631>(), "List<List<Map<String, List<Int>?>?>?>", "qqqn", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F632>(), "List<List<Map<String, List<Int?>?>?>?>", "qqqq", """{"v":[[{"k":[1]}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":[null]}]]}""")),
        Shape(jacksonTypeRef<F633>(), "List<List<Map<String, Map<String, Int>>>>", "nnnn", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F634>(), "List<List<Map<String, Map<String, Int?>>>>", "nnnq", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F635>(), "List<List<Map<String, Map<String, Int>?>>>", "nnqn", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F636>(), "List<List<Map<String, Map<String, Int?>?>>>", "nnqq", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F637>(), "List<List<Map<String, Map<String, Int>>?>>", "nqnn", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F638>(), "List<List<Map<String, Map<String, Int?>>?>>", "nqnq", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F639>(), "List<List<Map<String, Map<String, Int>?>?>>", "nqqn", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F640>(), "List<List<Map<String, Map<String, Int?>?>?>>", "nqqq", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
    )
private fun shapes16(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F641>(), "List<List<Map<String, Map<String, Int>>>?>", "qnnn", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F642>(), "List<List<Map<String, Map<String, Int?>>>?>", "qnnq", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F643>(), "List<List<Map<String, Map<String, Int>?>>?>", "qnqn", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F644>(), "List<List<Map<String, Map<String, Int?>?>>?>", "qnqq", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F645>(), "List<List<Map<String, Map<String, Int>>?>?>", "qqnn", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F646>(), "List<List<Map<String, Map<String, Int?>>?>?>", "qqnq", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F647>(), "List<List<Map<String, Map<String, Int>?>?>?>", "qqqn", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F648>(), "List<List<Map<String, Map<String, Int?>?>?>?>", "qqqq", """{"v":[[{"k":{"k":1}}]]}""", listOf("""{"v":[null]}""", """{"v":[[null]]}""", """{"v":[[{"k":null}]]}""", """{"v":[[{"k":{"k":null}}]]}""")),
        Shape(jacksonTypeRef<F649>(), "List<Map<String, List<List<Int>>>>", "nnnn", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F650>(), "List<Map<String, List<List<Int?>>>>", "nnnq", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F651>(), "List<Map<String, List<List<Int>?>>>", "nnqn", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F652>(), "List<Map<String, List<List<Int?>?>>>", "nnqq", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F653>(), "List<Map<String, List<List<Int>>?>>", "nqnn", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F654>(), "List<Map<String, List<List<Int?>>?>>", "nqnq", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F655>(), "List<Map<String, List<List<Int>?>?>>", "nqqn", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F656>(), "List<Map<String, List<List<Int?>?>?>>", "nqqq", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F657>(), "List<Map<String, List<List<Int>>>?>", "qnnn", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F658>(), "List<Map<String, List<List<Int?>>>?>", "qnnq", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F659>(), "List<Map<String, List<List<Int>?>>?>", "qnqn", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F660>(), "List<Map<String, List<List<Int?>?>>?>", "qnqq", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F661>(), "List<Map<String, List<List<Int>>?>?>", "qqnn", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F662>(), "List<Map<String, List<List<Int?>>?>?>", "qqnq", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F663>(), "List<Map<String, List<List<Int>?>?>?>", "qqqn", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F664>(), "List<Map<String, List<List<Int?>?>?>?>", "qqqq", """{"v":[{"k":[[1]]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[[null]]}]}""")),
        Shape(jacksonTypeRef<F665>(), "List<Map<String, List<Map<String, Int>>>>", "nnnn", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F666>(), "List<Map<String, List<Map<String, Int?>>>>", "nnnq", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F667>(), "List<Map<String, List<Map<String, Int>?>>>", "nnqn", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F668>(), "List<Map<String, List<Map<String, Int?>?>>>", "nnqq", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F669>(), "List<Map<String, List<Map<String, Int>>?>>", "nqnn", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F670>(), "List<Map<String, List<Map<String, Int?>>?>>", "nqnq", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F671>(), "List<Map<String, List<Map<String, Int>?>?>>", "nqqn", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F672>(), "List<Map<String, List<Map<String, Int?>?>?>>", "nqqq", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F673>(), "List<Map<String, List<Map<String, Int>>>?>", "qnnn", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F674>(), "List<Map<String, List<Map<String, Int?>>>?>", "qnnq", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F675>(), "List<Map<String, List<Map<String, Int>?>>?>", "qnqn", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F676>(), "List<Map<String, List<Map<String, Int?>?>>?>", "qnqq", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F677>(), "List<Map<String, List<Map<String, Int>>?>?>", "qqnn", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F678>(), "List<Map<String, List<Map<String, Int?>>?>?>", "qqnq", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F679>(), "List<Map<String, List<Map<String, Int>?>?>?>", "qqqn", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
        Shape(jacksonTypeRef<F680>(), "List<Map<String, List<Map<String, Int?>?>?>?>", "qqqq", """{"v":[{"k":[{"k":1}]}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":[null]}]}""", """{"v":[{"k":[{"k":null}]}]}""")),
    )
private fun shapes17(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F681>(), "List<Map<String, Map<String, List<Int>>>>", "nnnn", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F682>(), "List<Map<String, Map<String, List<Int?>>>>", "nnnq", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F683>(), "List<Map<String, Map<String, List<Int>?>>>", "nnqn", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F684>(), "List<Map<String, Map<String, List<Int?>?>>>", "nnqq", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F685>(), "List<Map<String, Map<String, List<Int>>?>>", "nqnn", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F686>(), "List<Map<String, Map<String, List<Int?>>?>>", "nqnq", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F687>(), "List<Map<String, Map<String, List<Int>?>?>>", "nqqn", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F688>(), "List<Map<String, Map<String, List<Int?>?>?>>", "nqqq", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F689>(), "List<Map<String, Map<String, List<Int>>>?>", "qnnn", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F690>(), "List<Map<String, Map<String, List<Int?>>>?>", "qnnq", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F691>(), "List<Map<String, Map<String, List<Int>?>>?>", "qnqn", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F692>(), "List<Map<String, Map<String, List<Int?>?>>?>", "qnqq", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F693>(), "List<Map<String, Map<String, List<Int>>?>?>", "qqnn", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F694>(), "List<Map<String, Map<String, List<Int?>>?>?>", "qqnq", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F695>(), "List<Map<String, Map<String, List<Int>?>?>?>", "qqqn", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F696>(), "List<Map<String, Map<String, List<Int?>?>?>?>", "qqqq", """{"v":[{"k":{"k":[1]}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":[null]}}]}""")),
        Shape(jacksonTypeRef<F697>(), "List<Map<String, Map<String, Map<String, Int>>>>", "nnnn", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F698>(), "List<Map<String, Map<String, Map<String, Int?>>>>", "nnnq", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F699>(), "List<Map<String, Map<String, Map<String, Int>?>>>", "nnqn", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F700>(), "List<Map<String, Map<String, Map<String, Int?>?>>>", "nnqq", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F701>(), "List<Map<String, Map<String, Map<String, Int>>?>>", "nqnn", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F702>(), "List<Map<String, Map<String, Map<String, Int?>>?>>", "nqnq", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F703>(), "List<Map<String, Map<String, Map<String, Int>?>?>>", "nqqn", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F704>(), "List<Map<String, Map<String, Map<String, Int?>?>?>>", "nqqq", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F705>(), "List<Map<String, Map<String, Map<String, Int>>>?>", "qnnn", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F706>(), "List<Map<String, Map<String, Map<String, Int?>>>?>", "qnnq", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F707>(), "List<Map<String, Map<String, Map<String, Int>?>>?>", "qnqn", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F708>(), "List<Map<String, Map<String, Map<String, Int?>?>>?>", "qnqq", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F709>(), "List<Map<String, Map<String, Map<String, Int>>?>?>", "qqnn", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F710>(), "List<Map<String, Map<String, Map<String, Int?>>?>?>", "qqnq", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F711>(), "List<Map<String, Map<String, Map<String, Int>?>?>?>", "qqqn", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F712>(), "List<Map<String, Map<String, Map<String, Int?>?>?>?>", "qqqq", """{"v":[{"k":{"k":{"k":1}}}]}""", listOf("""{"v":[null]}""", """{"v":[{"k":null}]}""", """{"v":[{"k":{"k":null}}]}""", """{"v":[{"k":{"k":{"k":null}}}]}""")),
        Shape(jacksonTypeRef<F713>(), "Map<String, List<List<List<Int>>>>", "nnnn", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F714>(), "Map<String, List<List<List<Int?>>>>", "nnnq", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F715>(), "Map<String, List<List<List<Int>?>>>", "nnqn", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F716>(), "Map<String, List<List<List<Int?>?>>>", "nnqq", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F717>(), "Map<String, List<List<List<Int>>?>>", "nqnn", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F718>(), "Map<String, List<List<List<Int?>>?>>", "nqnq", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F719>(), "Map<String, List<List<List<Int>?>?>>", "nqqn", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F720>(), "Map<String, List<List<List<Int?>?>?>>", "nqqq", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
    )
private fun shapes18(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F721>(), "Map<String, List<List<List<Int>>>?>", "qnnn", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F722>(), "Map<String, List<List<List<Int?>>>?>", "qnnq", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F723>(), "Map<String, List<List<List<Int>?>>?>", "qnqn", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F724>(), "Map<String, List<List<List<Int?>?>>?>", "qnqq", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F725>(), "Map<String, List<List<List<Int>>?>?>", "qqnn", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F726>(), "Map<String, List<List<List<Int?>>?>?>", "qqnq", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F727>(), "Map<String, List<List<List<Int>?>?>?>", "qqqn", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F728>(), "Map<String, List<List<List<Int?>?>?>?>", "qqqq", """{"v":{"k":[[[1]]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[[null]]]}}""")),
        Shape(jacksonTypeRef<F729>(), "Map<String, List<List<Map<String, Int>>>>", "nnnn", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F730>(), "Map<String, List<List<Map<String, Int?>>>>", "nnnq", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F731>(), "Map<String, List<List<Map<String, Int>?>>>", "nnqn", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F732>(), "Map<String, List<List<Map<String, Int?>?>>>", "nnqq", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F733>(), "Map<String, List<List<Map<String, Int>>?>>", "nqnn", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F734>(), "Map<String, List<List<Map<String, Int?>>?>>", "nqnq", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F735>(), "Map<String, List<List<Map<String, Int>?>?>>", "nqqn", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F736>(), "Map<String, List<List<Map<String, Int?>?>?>>", "nqqq", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F737>(), "Map<String, List<List<Map<String, Int>>>?>", "qnnn", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F738>(), "Map<String, List<List<Map<String, Int?>>>?>", "qnnq", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F739>(), "Map<String, List<List<Map<String, Int>?>>?>", "qnqn", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F740>(), "Map<String, List<List<Map<String, Int?>?>>?>", "qnqq", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F741>(), "Map<String, List<List<Map<String, Int>>?>?>", "qqnn", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F742>(), "Map<String, List<List<Map<String, Int?>>?>?>", "qqnq", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F743>(), "Map<String, List<List<Map<String, Int>?>?>?>", "qqqn", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F744>(), "Map<String, List<List<Map<String, Int?>?>?>?>", "qqqq", """{"v":{"k":[[{"k":1}]]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[[null]]}}""", """{"v":{"k":[[{"k":null}]]}}""")),
        Shape(jacksonTypeRef<F745>(), "Map<String, List<Map<String, List<Int>>>>", "nnnn", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F746>(), "Map<String, List<Map<String, List<Int?>>>>", "nnnq", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F747>(), "Map<String, List<Map<String, List<Int>?>>>", "nnqn", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F748>(), "Map<String, List<Map<String, List<Int?>?>>>", "nnqq", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F749>(), "Map<String, List<Map<String, List<Int>>?>>", "nqnn", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F750>(), "Map<String, List<Map<String, List<Int?>>?>>", "nqnq", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F751>(), "Map<String, List<Map<String, List<Int>?>?>>", "nqqn", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F752>(), "Map<String, List<Map<String, List<Int?>?>?>>", "nqqq", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F753>(), "Map<String, List<Map<String, List<Int>>>?>", "qnnn", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F754>(), "Map<String, List<Map<String, List<Int?>>>?>", "qnnq", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F755>(), "Map<String, List<Map<String, List<Int>?>>?>", "qnqn", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F756>(), "Map<String, List<Map<String, List<Int?>?>>?>", "qnqq", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F757>(), "Map<String, List<Map<String, List<Int>>?>?>", "qqnn", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F758>(), "Map<String, List<Map<String, List<Int?>>?>?>", "qqnq", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F759>(), "Map<String, List<Map<String, List<Int>?>?>?>", "qqqn", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
        Shape(jacksonTypeRef<F760>(), "Map<String, List<Map<String, List<Int?>?>?>?>", "qqqq", """{"v":{"k":[{"k":[1]}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":[null]}]}}""")),
    )
private fun shapes19(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F761>(), "Map<String, List<Map<String, Map<String, Int>>>>", "nnnn", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F762>(), "Map<String, List<Map<String, Map<String, Int?>>>>", "nnnq", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F763>(), "Map<String, List<Map<String, Map<String, Int>?>>>", "nnqn", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F764>(), "Map<String, List<Map<String, Map<String, Int?>?>>>", "nnqq", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F765>(), "Map<String, List<Map<String, Map<String, Int>>?>>", "nqnn", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F766>(), "Map<String, List<Map<String, Map<String, Int?>>?>>", "nqnq", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F767>(), "Map<String, List<Map<String, Map<String, Int>?>?>>", "nqqn", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F768>(), "Map<String, List<Map<String, Map<String, Int?>?>?>>", "nqqq", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F769>(), "Map<String, List<Map<String, Map<String, Int>>>?>", "qnnn", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F770>(), "Map<String, List<Map<String, Map<String, Int?>>>?>", "qnnq", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F771>(), "Map<String, List<Map<String, Map<String, Int>?>>?>", "qnqn", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F772>(), "Map<String, List<Map<String, Map<String, Int?>?>>?>", "qnqq", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F773>(), "Map<String, List<Map<String, Map<String, Int>>?>?>", "qqnn", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F774>(), "Map<String, List<Map<String, Map<String, Int?>>?>?>", "qqnq", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F775>(), "Map<String, List<Map<String, Map<String, Int>?>?>?>", "qqqn", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F776>(), "Map<String, List<Map<String, Map<String, Int?>?>?>?>", "qqqq", """{"v":{"k":[{"k":{"k":1}}]}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":[null]}}""", """{"v":{"k":[{"k":null}]}}""", """{"v":{"k":[{"k":{"k":null}}]}}""")),
        Shape(jacksonTypeRef<F777>(), "Map<String, Map<String, List<List<Int>>>>", "nnnn", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F778>(), "Map<String, Map<String, List<List<Int?>>>>", "nnnq", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F779>(), "Map<String, Map<String, List<List<Int>?>>>", "nnqn", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F780>(), "Map<String, Map<String, List<List<Int?>?>>>", "nnqq", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F781>(), "Map<String, Map<String, List<List<Int>>?>>", "nqnn", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F782>(), "Map<String, Map<String, List<List<Int?>>?>>", "nqnq", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F783>(), "Map<String, Map<String, List<List<Int>?>?>>", "nqqn", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F784>(), "Map<String, Map<String, List<List<Int?>?>?>>", "nqqq", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F785>(), "Map<String, Map<String, List<List<Int>>>?>", "qnnn", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F786>(), "Map<String, Map<String, List<List<Int?>>>?>", "qnnq", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F787>(), "Map<String, Map<String, List<List<Int>?>>?>", "qnqn", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F788>(), "Map<String, Map<String, List<List<Int?>?>>?>", "qnqq", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F789>(), "Map<String, Map<String, List<List<Int>>?>?>", "qqnn", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F790>(), "Map<String, Map<String, List<List<Int?>>?>?>", "qqnq", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F791>(), "Map<String, Map<String, List<List<Int>?>?>?>", "qqqn", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F792>(), "Map<String, Map<String, List<List<Int?>?>?>?>", "qqqq", """{"v":{"k":{"k":[[1]]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[[null]]}}}""")),
        Shape(jacksonTypeRef<F793>(), "Map<String, Map<String, List<Map<String, Int>>>>", "nnnn", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F794>(), "Map<String, Map<String, List<Map<String, Int?>>>>", "nnnq", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F795>(), "Map<String, Map<String, List<Map<String, Int>?>>>", "nnqn", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F796>(), "Map<String, Map<String, List<Map<String, Int?>?>>>", "nnqq", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F797>(), "Map<String, Map<String, List<Map<String, Int>>?>>", "nqnn", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F798>(), "Map<String, Map<String, List<Map<String, Int?>>?>>", "nqnq", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F799>(), "Map<String, Map<String, List<Map<String, Int>?>?>>", "nqqn", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F800>(), "Map<String, Map<String, List<Map<String, Int?>?>?>>", "nqqq", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
    )
private fun shapes20(): List<Shape> = listOf(
        Shape(jacksonTypeRef<F801>(), "Map<String, Map<String, List<Map<String, Int>>>?>", "qnnn", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F802>(), "Map<String, Map<String, List<Map<String, Int?>>>?>", "qnnq", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F803>(), "Map<String, Map<String, List<Map<String, Int>?>>?>", "qnqn", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F804>(), "Map<String, Map<String, List<Map<String, Int?>?>>?>", "qnqq", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F805>(), "Map<String, Map<String, List<Map<String, Int>>?>?>", "qqnn", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F806>(), "Map<String, Map<String, List<Map<String, Int?>>?>?>", "qqnq", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F807>(), "Map<String, Map<String, List<Map<String, Int>?>?>?>", "qqqn", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F808>(), "Map<String, Map<String, List<Map<String, Int?>?>?>?>", "qqqq", """{"v":{"k":{"k":[{"k":1}]}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":[null]}}}""", """{"v":{"k":{"k":[{"k":null}]}}}""")),
        Shape(jacksonTypeRef<F809>(), "Map<String, Map<String, Map<String, List<Int>>>>", "nnnn", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F810>(), "Map<String, Map<String, Map<String, List<Int?>>>>", "nnnq", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F811>(), "Map<String, Map<String, Map<String, List<Int>?>>>", "nnqn", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F812>(), "Map<String, Map<String, Map<String, List<Int?>?>>>", "nnqq", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F813>(), "Map<String, Map<String, Map<String, List<Int>>?>>", "nqnn", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F814>(), "Map<String, Map<String, Map<String, List<Int?>>?>>", "nqnq", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F815>(), "Map<String, Map<String, Map<String, List<Int>?>?>>", "nqqn", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F816>(), "Map<String, Map<String, Map<String, List<Int?>?>?>>", "nqqq", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F817>(), "Map<String, Map<String, Map<String, List<Int>>>?>", "qnnn", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F818>(), "Map<String, Map<String, Map<String, List<Int?>>>?>", "qnnq", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F819>(), "Map<String, Map<String, Map<String, List<Int>?>>?>", "qnqn", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F820>(), "Map<String, Map<String, Map<String, List<Int?>?>>?>", "qnqq", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F821>(), "Map<String, Map<String, Map<String, List<Int>>?>?>", "qqnn", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F822>(), "Map<String, Map<String, Map<String, List<Int?>>?>?>", "qqnq", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F823>(), "Map<String, Map<String, Map<String, List<Int>?>?>?>", "qqqn", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F824>(), "Map<String, Map<String, Map<String, List<Int?>?>?>?>", "qqqq", """{"v":{"k":{"k":{"k":[1]}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":[null]}}}}""")),
        Shape(jacksonTypeRef<F825>(), "Map<String, Map<String, Map<String, Map<String, Int>>>>", "nnnn", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F826>(), "Map<String, Map<String, Map<String, Map<String, Int?>>>>", "nnnq", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F827>(), "Map<String, Map<String, Map<String, Map<String, Int>?>>>", "nnqn", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F828>(), "Map<String, Map<String, Map<String, Map<String, Int?>?>>>", "nnqq", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F829>(), "Map<String, Map<String, Map<String, Map<String, Int>>?>>", "nqnn", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F830>(), "Map<String, Map<String, Map<String, Map<String, Int?>>?>>", "nqnq", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F831>(), "Map<String, Map<String, Map<String, Map<String, Int>?>?>>", "nqqn", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F832>(), "Map<String, Map<String, Map<String, Map<String, Int?>?>?>>", "nqqq", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F833>(), "Map<String, Map<String, Map<String, Map<String, Int>>>?>", "qnnn", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F834>(), "Map<String, Map<String, Map<String, Map<String, Int?>>>?>", "qnnq", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F835>(), "Map<String, Map<String, Map<String, Map<String, Int>?>>?>", "qnqn", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F836>(), "Map<String, Map<String, Map<String, Map<String, Int?>?>>?>", "qnqq", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F837>(), "Map<String, Map<String, Map<String, Map<String, Int>>?>?>", "qqnn", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F838>(), "Map<String, Map<String, Map<String, Map<String, Int?>>?>?>", "qqnq", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F839>(), "Map<String, Map<String, Map<String, Map<String, Int>?>?>?>", "qqqn", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
        Shape(jacksonTypeRef<F840>(), "Map<String, Map<String, Map<String, Map<String, Int?>?>?>?>", "qqqq", """{"v":{"k":{"k":{"k":{"k":1}}}}}""", listOf("""{"v":{"k":null}}""", """{"v":{"k":{"k":null}}}""", """{"v":{"k":{"k":{"k":null}}}}""", """{"v":{"k":{"k":{"k":{"k":null}}}}}""")),
    )

private fun shapes(): List<Shape> = listOf(shapes0(), shapes1(), shapes2(), shapes3(), shapes4(), shapes5(), shapes6(), shapes7(), shapes8(), shapes9(), shapes10(), shapes11(), shapes12(), shapes13(), shapes14(), shapes15(), shapes16(), shapes17(), shapes18(), shapes19(), shapes20(), ).flatten()

class TmpFuzzProbe {
    @Test
    fun run() {
        val on = jsonMapper { addModule(kotlinModule()) }
        val off = jsonMapper { addModule(kotlinModule { disable(KotlinFeature.StrictNullChecks) }) }
        val problems = ArrayList<String>()
        var checks = 0

        fun read(mapper: ObjectMapper, json: String, ref: TypeReference<*>): String = try {
            on.writeValueAsString(mapper.readValue(json, ref))
        } catch (e: InvalidNullException) {
            "!InvalidNullException"
        } catch (e: Throwable) {
            "!" + e.javaClass.simpleName
        }

        val all = shapes()
        for (shape in all) {
            checks++
            val validOn = read(on, shape.valid, shape.ref)
            val validOff = read(off, shape.valid, shape.ref)
            if (validOn != validOff || validOn.startsWith("!")) problems += "VALID ${shape.type} ${shape.valid}: on=$validOn off=$validOff"

            shape.nulls.forEachIndexed { level, json ->
                checks++
                val resultOn = read(on, json, shape.ref)
                val resultOff = read(off, json, shape.ref)
                if (resultOff.startsWith("!")) problems += "OFF-FAILS ${shape.type} level=$level $json: off=$resultOff"
                if (shape.flags[level] == 'n') {
                    if (resultOn != "!InvalidNullException") problems += "MISSED ${shape.type} level=$level $json: on=$resultOn"
                } else if (resultOn != resultOff) {
                    problems += "FALSE-REJECT ${shape.type} level=$level $json: on=$resultOn off=$resultOff"
                }
            }
        }

        val file = File(System.getProperty("probe.out") ?: "target/fuzz-probe.txt")
        file.parentFile?.mkdirs()
        file.writeText(problems.joinToString("\n"))
        println("FUZZ shapes=${all.size} checks=$checks problems=${problems.size} missed=${problems.count { it.startsWith("MISSED") }} falseReject=${problems.count { it.startsWith("FALSE-REJECT") }} other=${problems.count { !it.startsWith("MISSED") && !it.startsWith("FALSE-REJECT") }}")
    }
}
