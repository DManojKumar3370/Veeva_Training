package java_concepts.access;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentAccessTest {
    @Test void readsPrivateFieldsThroughGetters() {
        // Age is fictional practice data.
        Student student = new Student("Manoj", "23P31A4411", 20);
        assertEquals("Manoj", student.getName());
        assertEquals("23P31A4411", student.getRollNumber());
        student.setAge(21);
        assertEquals(21, student.getAge());
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-1));
    }
}
