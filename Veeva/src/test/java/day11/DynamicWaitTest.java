package day11;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class DynamicWaitTest extends BrowserTest {
    @Test void waitsUntilHiddenElementBecomesVisible() {
        assertFalse(driver.findElement(By.id("hidden-message")).isDisplayed());
        driver.findElement(By.id("show")).click();
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("hidden-message")));
        assertEquals("Now visible", message.getText());
    }
}
