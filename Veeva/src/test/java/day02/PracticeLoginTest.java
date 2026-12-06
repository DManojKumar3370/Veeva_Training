package day02;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.ExternalBrowserTest;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PracticeLoginTest extends ExternalBrowserTest {
    @Test void submitsPracticeLoginAndChecksLogoutLink() {
        String username = requiredEnvironment("PRACTICE_USERNAME");
        String password = requiredEnvironment("PRACTICE_PASSWORD");
        open("https://practicetestautomation.com/practice-test-login/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("submit")).click();
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Log out"))).isDisplayed());
    }
}
