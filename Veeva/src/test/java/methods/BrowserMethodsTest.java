package methods;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WindowType;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class BrowserMethodsTest extends BrowserTest {
    @Test void readsMetadataAndClosesSpecificTab() {
        assertEquals(server.url("/practice.html"), driver.getCurrentUrl());
        assertTrue(driver.getPageSource().contains("Automation practice"));
        String original = driver.getWindowHandle();
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(server.url("/details.html"));
        assertEquals(2, driver.getWindowHandles().size());
        assertEquals("Student details", driver.getTitle());
        driver.close(); // close affects the current tab; teardown quit ends the session.
        driver.switchTo().window(original);
        assertEquals(1, driver.getWindowHandles().size());
    }
}
