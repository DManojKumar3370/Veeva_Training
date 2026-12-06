package day02;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.ExternalBrowserTest;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class SauceDemoLoginTest extends ExternalBrowserTest {
    @Test void logsInToDemoStore() {
        String username = requiredEnvironment("SAUCE_USERNAME");
        String password = requiredEnvironment("SAUCE_PASSWORD");
        open("https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        assertFalse(driver.findElements(By.className("inventory_item")).isEmpty());
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300)");
    }
}
