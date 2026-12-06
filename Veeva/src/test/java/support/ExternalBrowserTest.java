package support;

import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/** Opt-in live-site lessons. Missing credentials skip before opening a browser. */
@Tag("external")
public abstract class ExternalBrowserTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String requiredEnvironment(String name) {
        String value = System.getenv(name);
        assumeTrue(value != null && !value.isBlank(), "Set " + name + " to run this external lesson");
        return value;
    }
    protected void open(String url) {
        driver = BrowserFactory.create(System.getProperty("browser", "chrome"));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get(url);
    }
    @AfterEach void close() {
        if (driver != null) driver.quit();
    }
}
