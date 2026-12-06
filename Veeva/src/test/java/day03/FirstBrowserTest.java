package day03;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class FirstBrowserTest extends BrowserTest {
    @Test void loadsFirstPage() {
        assertEquals("Automation practice", driver.findElement(By.tagName("h1")).getText());
    }
}
