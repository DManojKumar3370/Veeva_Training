package day08;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class XPathExpressionsTest extends BrowserTest {
    @Test void usesXPathFunctionsAndBooleanOperators() {
        String[] expressions = {
            "//input[@data-qa='login-email']",
            "//input[@type='email'][@name='email']",
            "//input[@type='email' and @name='email']",
            "//input[contains(@data-qa,'email')]",
            "//input[starts-with(@data-qa,'login-')]",
            "//input[@type='email' or @name='missing']"
        };
        for (String expression : expressions) {
            assertEquals("email", driver.findElement(By.xpath(expression)).getDomAttribute("id"));
        }
        assertEquals("Save student", driver.findElement(By.xpath("//button[text()='Save student']")).getText());
        assertTrue(driver.findElement(By.xpath("//a[normalize-space()='Student details']")).isDisplayed());
    }
}
