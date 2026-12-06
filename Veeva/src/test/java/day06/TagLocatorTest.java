package day06;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class TagLocatorTest extends BrowserTest {
    @Test void readsHeadingAndCountsLinks() {
        assertEquals("Automation practice", driver.findElement(By.tagName("h1")).getText());
        assertEquals(2, driver.findElements(By.tagName("a")).size());
    }
}
