package checkboxes_alerts;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class DelayedAlertTest extends BrowserTest {
    @Test void waitsForAlertBeforeAccepting() {
        driver.findElement(By.id("delayed-alert")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        assertEquals("Ready", alert.getText());
        alert.accept();
    }
}
