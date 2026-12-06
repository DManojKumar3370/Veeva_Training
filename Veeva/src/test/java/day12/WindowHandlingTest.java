package day12;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class WindowHandlingTest extends BrowserTest {
    @Test void switchesToNewTabAndReturnsToParent() {
        checkChild("new-tab");
    }
    @Test void switchesToPopupAndClosesOnlyChild() {
        checkChild("new-window");
    }
    private void checkChild(String buttonId) {
        String parent = driver.getWindowHandle();
        driver.findElement(By.id(buttonId)).click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(parent)) {
                driver.switchTo().window(handle);
                wait.until(ExpectedConditions.titleIs("Student details"));
                driver.findElement(By.id("first-name")).sendKeys("Manoj");
                assertEquals("Manoj", driver.findElement(By.id("first-name")).getDomProperty("value"));
                driver.findElement(By.id("child-alert")).click();
                wait.until(ExpectedConditions.alertIsPresent()).accept();
                driver.close();
                break;
            }
        }
        driver.switchTo().window(parent);
        assertEquals(1, driver.getWindowHandles().size());
        assertEquals("Manoj's automation practice", driver.getTitle());
    }
}
