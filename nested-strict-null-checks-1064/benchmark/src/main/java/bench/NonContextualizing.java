package bench;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.json.JsonMapper;

/**
 * Deserialization through a container deserializer that uses an assigned content deserializer without contextualizing it.
 * The prototype takes its stand-in back from such a deserializer, so this is expected to be the same as the baseline.
 */
@State(Scope.Benchmark)
public class NonContextualizing {
    private JsonMapper mapper;
    private JavaType linkedOfList;

    @Setup(Level.Trial)
    public void setUp() {
        mapper = Mappers.create("NonContextualizing");
        linkedOfList = mapper.constructType(LinkedOfList.class);
    }

    @Benchmark
    public Object d1_linkedOfList() { return mapper.readValue(Inputs.nested, linkedOfList); }

    @Benchmark
    public Object d2_linkedOfListLarge() { return mapper.readValue(Inputs.nestedLarge, linkedOfList); }
}
