import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Executes the unchanged programs against representative console inputs. */
public class DayOneRegressionTest {
    static Stream<Arguments> examples() {
        return Stream.of(
            Arguments.of("Q01_SumOfDigits", "-123\n", "6"),
            Arguments.of("Q01_SumOfDigits", "0\n", "0"),
            Arguments.of("Q02_PrimeNumbers", "1 10\n", "2 3 5 7"),
            Arguments.of("Q02_PrimeNumbers", "14 16\n", "None"),
            Arguments.of("Q03_ElectricityBill", "100\n", "200.00"),
            Arguments.of("Q03_ElectricityBill", "250\n", "650.00"),
            Arguments.of("Q04_SecondLargest", "5 9 9 4 2 1\n", "4"),
            Arguments.of("Q04_SecondLargest", "3 7 7 7\n", "None"),
            Arguments.of("Q05_MultiplicationTable", "3 2\n", "3 x 1 = 3\n3 x 2 = 6"),
            Arguments.of("Q06_RotateArray", "4 1 2 3 4 1\n", "4 1 2 3"),
            Arguments.of("Q06_RotateArray", "0 3\n", ""),
            Arguments.of("Q07_ShapeArea", "1 2\n", "12.56"),
            Arguments.of("Q07_ShapeArea", "2 3 4\n", "12.00"),
            Arguments.of("Q07_ShapeArea", "3 3 4\n", "6.00"),
            Arguments.of("Q07_ShapeArea", "8\n", "Invalid Choice"),
            Arguments.of("Q08_MaximumSubarray", "4 -3 -2 -8 -4\n", "-2"),
            Arguments.of("Q08_MaximumSubarray", "5 -2 3 4 -1 2\n", "8"),
            Arguments.of("Q09_MethodOverloading", "1 2 3\n", "5"),
            Arguments.of("Q09_MethodOverloading", "2 2 3 4\n", "9"),
            Arguments.of("Q09_MethodOverloading", "3 1.5 2.5\n", "4.0"),
            Arguments.of("Q10_EquilibriumIndex", "5 1 3 5 2 2\n", "2"),
            Arguments.of("Q10_EquilibriumIndex", "3 1 2 3\n", "-1")
        );
    }
    @ParameterizedTest @MethodSource("examples")
    void preservesConsoleBehavior(String className, String input, String expected) throws Exception {
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(captured, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(output);
            Class.forName(className).getMethod("main", String[].class)
                    .invoke(null, (Object) new String[0]);
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
        assertEquals(expected, captured.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").strip());
    }
}
