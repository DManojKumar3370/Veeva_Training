package day04;

import java.net.URI;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

@Tag("external")
public class PortalLoginTest {
    private WebDriver driver;
    private WebDriverWait wait;

    private void openBrowser(String url) throws Exception {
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
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get(url);
    }

    @Test void logsInWithEnvironmentCredentials() throws Exception {
        String password = requiredEnvironment("PORTAL_PASSWORD");
        // Supply the actual post-login marker; never assume a click means success.
        String successSelector = requiredEnvironment("PORTAL_SUCCESS_CSS");
        String rollNumber = System.getenv().getOrDefault("PORTAL_ROLL_NUMBER", "23P31A4411");
        openBrowser("https://maya.adityauniversity.in/");
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Login"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("roll_no"))).sendKeys(rollNumber);
        driver.findElement(By.name("password")).sendKeys(password);
        var submit = driver.findElement(By.cssSelector("button[type='submit']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", submit);
        submit.click();
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(successSelector))).isDisplayed());
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) driver.quit();
    }

    private String requiredEnvironment(String name) {
        String value = System.getenv(name);
        assumeTrue(value != null && !value.isBlank(), "Set " + name + " to run this external lesson");
        return value;
    }
}
