package day09;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class ElementStateTest extends BrowserTest {
    @Test void readsValuesTextAndElementStates() {
        WebElement rollNumber = driver.findElement(By.id("roll-number"));
        rollNumber.sendKeys("23P31A4411");
        assertEquals("23P31A4411", rollNumber.getDomProperty("value"));
        assertTrue(rollNumber.isDisplayed());
        assertTrue(rollNumber.isEnabled());
        assertFalse(driver.findElement(By.id("disabled-field")).isEnabled());
        WebElement choice = driver.findElement(By.id("java-radio"));
        assertFalse(choice.isSelected());
        choice.click();
        assertTrue(choice.isSelected());
        assertEquals("Automation practice", driver.findElement(By.tagName("h1")).getText());
    }
}
