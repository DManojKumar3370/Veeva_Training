package day02;

import java.net.URI;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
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
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.jupiter.api.Assertions.*;

@Tag("browser")
public class LoginLocatorsTest {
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

    @Test void locatesStudentFieldsByNameAndXPath() {
        driver.findElement(By.name("roll_no")).sendKeys("STUDENT-001");
        driver.findElement(By.xpath("//input[@name='studentName']")).sendKeys("Sample User");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(By.id("save")));
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        assertEquals("Sample User - STUDENT-001", driver.findElement(By.id("saved-student")).getText());
    }
    @Test void opensPageAndClicksRelativeXPathLink() {
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[@id='details-link']")).click();
        assertEquals("Student details", driver.getTitle());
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
