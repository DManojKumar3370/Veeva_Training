package methods.waiting_methods;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import java.time.Duration;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class WaitStrategiesTest extends BrowserTest {
    @Test void implicitWaitFindsElementAddedLater() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.findElement(By.id("start")).click();
        assertEquals("Ready to learn", driver.findElement(By.id("loaded")).getText());
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }
    @Test void explicitWaitChecksVisibility() {
        driver.findElement(By.id("start")).click();
        assertEquals("Ready to learn", wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("loaded"))).getText());
    }
    @Test void fluentWaitUsesPollingAndSeleniumException() {
        driver.findElement(By.id("start")).click();
        WebElement result = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(3))
                .pollingEvery(Duration.ofMillis(100))
                .ignoring(NoSuchElementException.class)
                .until(browser -> browser.findElement(By.id("loaded")));
        assertEquals("Ready to learn", result.getText());
    }
    @Test void fixedSleepIsOnlyADemonstration() throws InterruptedException {
        // A fixed pause wastes time and does not guarantee readiness.
        Thread.sleep(100);
        assertEquals("Manoj's automation practice", driver.getTitle());
    }
}
