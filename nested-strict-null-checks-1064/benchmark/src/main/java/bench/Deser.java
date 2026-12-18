package bench;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.json.JsonMapper;

/**
 * Deserialization through the deserializers of databind itself.
 * In single-shot mode the first call includes building the deserializer of the class.
 */
@State(Scope.Benchmark)
public class Deser {
    @Param({"Default", "StrictOff"})
    public String mapperName;

    private JsonMapper mapper;
    private JavaType array, list, map, listOfList, mapOfList, listOfMap, arrayOfArray, threeLevels, listOfNullableList, fiveProps;

    @Setup(Level.Trial)
    public void setUp() {
        mapper = Mappers.create(mapperName);
        array = mapper.constructType(ArrayWrapper.class);
        list = mapper.constructType(ListWrapper.class);
        map = mapper.constructType(MapWrapper.class);
        listOfList = mapper.constructType(ListOfList.class);
        mapOfList = mapper.constructType(MapOfList.class);
        listOfMap = mapper.constructType(ListOfMap.class);
        arrayOfArray = mapper.constructType(ArrayOfArray.class);
        threeLevels = mapper.constructType(ThreeLevels.class);
        listOfNullableList = mapper.constructType(ListOfNullableList.class);
        fiveProps = mapper.constructType(FiveProps.class);
    }

    @Benchmark
    public Object a1_flatArray() { return mapper.readValue(Inputs.flat, array); }

    @Benchmark
    public Object a2_flatList() { return mapper.readValue(Inputs.flat, list); }

    @Benchmark
    public Object a3_flatMap() { return mapper.readValue(Inputs.flatMap, map); }

    @Benchmark
    public Object b1_listOfList() { return mapper.readValue(Inputs.nested, listOfList); }

    @Benchmark
    public Object b2_mapOfList() { return mapper.readValue(Inputs.nestedMapOfList, mapOfList); }

    @Benchmark
    public Object b3_listOfMap() { return mapper.readValue(Inputs.nestedListOfMap, listOfMap); }

    @Benchmark
    public Object b4_arrayOfArray() { return mapper.readValue(Inputs.nested, arrayOfArray); }

    @Benchmark
    public Object b5_threeLevels() { return mapper.readValue(Inputs.threeLevels, threeLevels); }

    @Benchmark
    public Object b6_listOfNullableList() { return mapper.readValue(Inputs.nested, listOfNullableList); }

    @Benchmark
    public Object b7_listOfListLarge() { return mapper.readValue(Inputs.nestedLarge, listOfList); }

    @Benchmark
    public Object c1_fiveProps() { return mapper.readValue(Inputs.fiveProps, fiveProps); }
}
