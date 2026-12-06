package keyboard_action;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class KeyboardSubmissionTest extends BrowserTest {
    @Test void submitsFormWithEnterKey() {
        driver.findElement(By.id("student-name")).sendKeys("Manoj");
        driver.findElement(By.id("roll-number")).sendKeys("23P31A4411", Keys.ENTER);
        assertEquals("Manoj - 23P31A4411", driver.findElement(By.id("saved-student")).getText());
    }
}
