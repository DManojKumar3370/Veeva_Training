package day02;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class LoginLocatorsTest extends BrowserTest {
    @Test void locatesStudentFieldsByNameAndXPath() {
        driver.findElement(By.name("roll_no")).sendKeys("23P31A4411");
        driver.findElement(By.xpath("//input[@name='studentName']")).sendKeys("Manoj");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(By.id("save")));
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        assertEquals("Manoj - 23P31A4411", driver.findElement(By.id("saved-student")).getText());
    }
    @Test void opensPageAndClicksRelativeXPathLink() {
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[@id='details-link']")).click();
        assertEquals("Student details", driver.getTitle());
    }
}
