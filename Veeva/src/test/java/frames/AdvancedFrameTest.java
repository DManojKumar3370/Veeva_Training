package frames;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class AdvancedFrameTest extends BrowserTest {
    @Test void handlesSandboxMessageAndSrcdocInput() {
        driver.get(server.url("/frames.html"));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("sandbox-frame"));
        driver.findElement(By.id("send-message")).click();
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.textToBe(By.id("message-log"), "Hello from sandbox"));
        driver.switchTo().frame("srcdoc-frame");
        driver.findElement(By.id("inline-name")).sendKeys("Manoj");
        assertEquals("Manoj", driver.findElement(By.id("inline-name")).getDomProperty("value"));
        driver.switchTo().defaultContent();
    }
}
