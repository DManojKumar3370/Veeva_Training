package locators;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class UniqueLocatorTest extends BrowserTest {
    @Test void usesIdNameClassTagAndLinkLocators() {
        driver.findElement(By.name("studentName")).sendKeys("Manoj");
        assertEquals("Manoj", driver.findElement(By.id("student-name")).getDomProperty("value"));
        assertEquals(3, driver.findElements(By.className("student-field")).size());
        assertEquals(2, driver.findElements(By.tagName("a")).size());
        driver.findElement(By.linkText("Student details")).click();
        assertEquals("Student details", driver.getTitle());
        driver.navigate().back();
        driver.findElement(By.partialLinkText("Student det")).click();
        assertEquals("Student details", driver.getTitle());
    }
}
