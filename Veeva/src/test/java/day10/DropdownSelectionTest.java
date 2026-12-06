package day10;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import support.BrowserTest;
import static org.junit.jupiter.api.Assertions.*;

public class DropdownSelectionTest extends BrowserTest {
    @Test void selectsSingleOptionByIndexTextAndValue() {
        Select course = new Select(driver.findElement(By.id("course")));
        assertFalse(course.isMultiple());
        assertEquals(4, course.getOptions().size());
        course.selectByIndex(1);
        assertEquals("Java", course.getFirstSelectedOption().getText());
        course.selectByVisibleText("Selenium");
        assertEquals("selenium", course.getFirstSelectedOption().getDomAttribute("value"));
        course.selectByValue("maven");
        assertEquals("Maven", course.getAllSelectedOptions().get(0).getText());
    }
    @Test void selectsAndDeselectsMultipleOptions() {
        Select tools = new Select(driver.findElement(By.id("tools")));
        assertTrue(tools.isMultiple());
        tools.selectByValue("idea");
        tools.selectByIndex(1);
        tools.selectByVisibleText("VS Code");
        assertEquals(3, tools.getAllSelectedOptions().size());
        tools.deselectByValue("idea");
        tools.deselectByIndex(1);
        tools.deselectByVisibleText("VS Code");
        assertEquals(0, tools.getAllSelectedOptions().size());
        tools.selectByIndex(0);
        tools.deselectAll();
        assertTrue(tools.getAllSelectedOptions().isEmpty());
    }
}
