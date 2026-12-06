package day04;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.ExternalBrowserTest;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PortalLoginTest extends ExternalBrowserTest {
    @Test void logsInWithEnvironmentCredentials() {
        String password = requiredEnvironment("PORTAL_PASSWORD");
        // Supply the actual post-login marker; never assume a click means success.
        String successSelector = requiredEnvironment("PORTAL_SUCCESS_CSS");
        String rollNumber = System.getenv().getOrDefault("PORTAL_ROLL_NUMBER", "23P31A4411");
        open("https://maya.adityauniversity.in/");
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Login"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("roll_no"))).sendKeys(rollNumber);
        driver.findElement(By.name("password")).sendKeys(password);
        var submit = driver.findElement(By.cssSelector("button[type='submit']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", submit);
        submit.click();
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(successSelector))).isDisplayed());
    }
}
