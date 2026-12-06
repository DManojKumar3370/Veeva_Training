package support;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

@Tag("browser")
public abstract class BrowserTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected PracticeServer server;

    @BeforeEach void openBrowser() throws Exception {
        server = new PracticeServer();
        driver = BrowserFactory.create(System.getProperty("browser", "chrome"));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(server.url("/practice.html"));
    }
    @AfterEach void closeBrowser() {
        try {
            if (driver != null) driver.quit();
        } finally {
            if (server != null) server.close();
        }
    }
}
