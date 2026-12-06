package frames;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class FrameSwitchingTest extends BrowserTest {
    @Test void switchesByIndexNameAndElement() {
        driver.get(server.url("/frames.html"));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));
        assertEquals("Replace this text", driver.findElement(By.id("editor")).getText());
        driver.switchTo().defaultContent();
        driver.switchTo().frame("editor-frame");
        WebElement editor = driver.findElement(By.id("editor"));
        editor.clear();
        editor.sendKeys("Manoj - 23P31A4411");
        assertEquals("Manoj - 23P31A4411", editor.getText());
        driver.switchTo().defaultContent();
        driver.switchTo().frame(driver.findElement(By.id("editor-frame")));
        assertEquals("Manoj - 23P31A4411", driver.findElement(By.id("editor")).getText());
        driver.switchTo().defaultContent();
    }
}
