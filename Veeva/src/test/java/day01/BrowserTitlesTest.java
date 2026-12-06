package day01;
import org.junit.jupiter.api.Test;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class BrowserTitlesTest extends BrowserTest {
    @Test void opensPagesAndReadsTitles() {
        assertEquals("Manoj's automation practice", driver.getTitle());
        driver.get(server.url("/details.html"));
        assertEquals("Student details", driver.getTitle());
    }
}
