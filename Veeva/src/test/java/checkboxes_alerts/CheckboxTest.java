package checkboxes_alerts;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class CheckboxTest extends BrowserTest {
    @Test void selectsSpecificAllAndFirstTwoCheckboxes() {
        WebElement monday = driver.findElement(By.id("monday"));
        monday.click();
        assertTrue(monday.isSelected());
        List<WebElement> days = driver.findElements(By.cssSelector("input[name='day']"));
        for (WebElement day : days) {
            if (!day.isSelected()) day.click();
            assertTrue(day.isSelected());
        }
        for (WebElement day : days) day.click();
        for (int index = 0; index < days.size(); index++) {
            if (index < 2) days.get(index).click();
            assertEquals(index < 2, days.get(index).isSelected());
        }
    }
}
