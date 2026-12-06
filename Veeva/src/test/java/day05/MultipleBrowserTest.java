package day05;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import support.BrowserFactory;
import support.PracticeServer;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("browser")
public class MultipleBrowserTest {
    @ParameterizedTest
    @ValueSource(strings = {"chrome", "edge", "firefox"})
    void opensAndClosesEachBrowser(String browser) throws Exception {
        try (PracticeServer server = new PracticeServer()) {
            WebDriver driver = BrowserFactory.create(browser);
            try {
                driver.get(server.url("/details.html"));
                assertEquals("Student details", driver.getTitle());
            } finally {
                driver.quit();
            }
        }
    }
}
