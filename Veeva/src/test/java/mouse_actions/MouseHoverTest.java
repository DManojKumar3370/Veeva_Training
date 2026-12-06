package mouse_actions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class MouseHoverTest extends BrowserTest {
    @Test void revealsStudentDetailsOnHover() {
        assertFalse(driver.findElement(By.id("hover-details")).isDisplayed());
        new Actions(driver).moveToElement(driver.findElement(By.id("hover-card"))).perform();
        WebElement details = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("hover-details")));
        assertEquals("Manoj - 23P31A4411", details.getText());
    }
}
