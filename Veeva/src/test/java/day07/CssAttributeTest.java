package day07;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class CssAttributeTest extends BrowserTest {
    @Test void usesIdClassAndAttributeSelectors() {
        driver.findElement(By.cssSelector("input#student-name")).sendKeys("Manoj");
        driver.findElement(By.cssSelector("input.student-field[name='roll_no']")).sendKeys("23P31A4411");
        driver.findElement(By.cssSelector("textarea[placeholder='Current Address']")).sendKeys("Practice address");
        assertEquals(3, driver.findElements(By.cssSelector(".student-field")).size());
        assertEquals("Manoj", driver.findElement(By.id("student-name")).getDomProperty("value"));
    }
}
