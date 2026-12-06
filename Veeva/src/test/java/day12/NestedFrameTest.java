package day12;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class NestedFrameTest extends BrowserTest {
    @Test void returnsToParentAndTopLevel() {
        driver.get(server.url("/frames.html"));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("outer-frame"));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("inner-frame"));
        assertEquals("Manoj", driver.findElement(By.tagName("h1")).getText());
        driver.switchTo().parentFrame();
        assertEquals("Outer frame", driver.findElement(By.tagName("h1")).getText());
        driver.switchTo().defaultContent();
        assertTrue(driver.findElement(By.id("outer-frame")).isDisplayed());
    }
}
