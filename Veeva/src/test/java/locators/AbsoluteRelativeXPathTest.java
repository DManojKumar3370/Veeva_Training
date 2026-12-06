package locators;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class AbsoluteRelativeXPathTest extends BrowserTest {
    @Test void findsSameElementWithAbsoluteAndRelativeXPath() {
        WebElement absolute = driver.findElement(By.xpath("/html/body/section[1]/form/label[1]/input"));
        WebElement relative = driver.findElement(By.xpath("//input[@id='student-name']"));
        assertEquals(absolute, relative);
        relative.sendKeys("Manoj");
        assertEquals("Manoj", absolute.getDomProperty("value"));
    }
}
