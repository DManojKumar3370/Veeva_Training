package java_concepts.oops.polymorphism;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShapePolymorphismTest {
    @Test void overriddenMethodsUseActualShape() {
        Shape[] shapes = {new Circle(2), new Square(3), new Triangle(4, 5)};
        double[] expectedAreas = {4 * Math.PI, 9, 10};
        for (int index = 0; index < shapes.length; index++) {
            assertEquals(expectedAreas[index], shapes[index].area(), 0.000001);
        }
        assertEquals(0, new Circle(0).area());
        assertThrows(IllegalArgumentException.class, () -> new Square(-2));
    }
}
