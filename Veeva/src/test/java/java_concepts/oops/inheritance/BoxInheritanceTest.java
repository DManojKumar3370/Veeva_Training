package java_concepts.oops.inheritance;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoxInheritanceTest {
    @Test void constructorOverloadingAndCopying() {
        assertEquals(0, new Box().volume());
        assertEquals(27, new Box(3).volume());
        Box original = new Box(2, 3, 4);
        assertEquals(24, new Box(original).volume());
        assertThrows(IllegalArgumentException.class, () -> new Box(-1));
    }
    @Test void childCallsParentConstructor() {
        WeightedBox parcel = new WeightedBox(2, 3, 4, 5);
        Box parentReference = parcel;
        assertEquals(24, parentReference.volume());
        assertEquals(5, parcel.getWeight());
        assertEquals(0, new WeightedBox().getWeight());
    }
}
