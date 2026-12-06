package day12;

import java.net.URI;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.jupiter.api.Assertions.*;

@Tag("browser")
public class DialogTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void openBrowser() throws Exception {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        // Leave this unset to let Selenium start the driver locally.
        String remoteUrl = System.getProperty("webdriver." + browser + ".remoteUrl");
        switch (browser) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) chromeOptions.addArguments("--headless=new");
                driver = remoteUrl == null ? new ChromeDriver(chromeOptions)
                        : new RemoteWebDriver(URI.create(remoteUrl).toURL(), chromeOptions);
                break;
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) edgeOptions.addArguments("--headless=new");
                driver = remoteUrl == null ? new EdgeDriver(edgeOptions)
                        : new RemoteWebDriver(URI.create(remoteUrl).toURL(), edgeOptions);
                break;
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) firefoxOptions.addArguments("-headless");
                driver = remoteUrl == null ? new FirefoxDriver(firefoxOptions)
                        : new RemoteWebDriver(URI.create(remoteUrl).toURL(), firefoxOptions);
                break;
            default:
                throw new IllegalArgumentException("Choose chrome, edge, or firefox");
        }
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1280, 1000));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(pageUrl("/practice.html"));
    }

    @Test void acceptsAlertAndHandlesBothConfirmChoices() {
        driver.findElement(By.id("alert")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        assertEquals("Welcome to practice", alert.getText());
        alert.accept();
        driver.findElement(By.id("confirm")).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        assertEquals("Accepted", driver.findElement(By.id("dialog-result")).getText());
        driver.findElement(By.id("confirm")).click();
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
        assertEquals("Cancelled", driver.findElement(By.id("dialog-result")).getText());
    }
    @Test void entersAndCancelsPrompt() {
        driver.findElement(By.id("prompt")).click();
        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        prompt.sendKeys("Sample User");
        prompt.accept();
        assertEquals("Sample User", driver.findElement(By.id("dialog-result")).getText());
        driver.findElement(By.id("prompt")).click();
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
        assertEquals("Cancelled", driver.findElement(By.id("dialog-result")).getText());
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) driver.quit();
    }

    private String pageUrl(String page) {
        java.net.URL resource = getClass().getResource("/pages" + page);
        if (resource == null) throw new IllegalStateException("Missing practice page: " + page);
        return resource.toExternalForm();
    }
}
