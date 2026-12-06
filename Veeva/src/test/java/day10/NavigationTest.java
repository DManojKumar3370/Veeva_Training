package day10;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class NavigationTest extends BrowserTest {
    @Test void goesBackForwardAndRefreshes() {
        driver.navigate().to(server.url("/details.html"));
        assertEquals("Student details", driver.getTitle());
        driver.navigate().back();
        assertEquals("Manoj's automation practice", driver.getTitle());
        driver.navigate().forward();
        assertEquals("Student details", driver.getTitle());
        driver.navigate().refresh();
        assertEquals("Manoj", driver.findElement(By.tagName("h1")).getText());
    }
}
