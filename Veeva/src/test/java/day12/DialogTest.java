package day12;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class DialogTest extends BrowserTest {
    @Test void acceptsAlertAndHandlesBothConfirmChoices() {
        driver.findElement(By.id("alert")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        assertEquals("Welcome Manoj", alert.getText());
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
        prompt.sendKeys("Manoj");
        prompt.accept();
        assertEquals("Manoj", driver.findElement(By.id("dialog-result")).getText());
        driver.findElement(By.id("prompt")).click();
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
        assertEquals("Cancelled", driver.findElement(By.id("dialog-result")).getText());
    }
}
