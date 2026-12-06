package day04;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTextBoxTest extends BrowserTest {
    @Test void fillsAndSubmitsTextBoxes() {
        driver.findElement(By.id("student-name")).sendKeys("Manoj");
        driver.findElement(By.id("roll-number")).sendKeys("23P31A4411");
        driver.findElement(By.id("email")).sendKeys("manoj@example.test");
        driver.findElement(By.id("address")).sendKeys("Practice address");
        driver.findElement(By.id("save")).click();
        assertEquals("Manoj - 23P31A4411", driver.findElement(By.id("saved-student")).getText());
    }
}
