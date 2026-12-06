package dropdowns;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class CustomDropdownTest extends BrowserTest {
    @Test void revealsHiddenOptionAndSelectsItWithoutSelectClass() {
        assertFalse(driver.findElement(By.id("fruit-mango")).isDisplayed());
        driver.findElement(By.id("fruit-toggle")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option' and normalize-space()='Mango']"))).click();
        assertEquals("Mango", driver.findElement(By.id("fruit-result")).getText());
        assertEquals("true", driver.findElement(By.id("fruit-toggle")).getDomAttribute("aria-expanded"));
    }
}
