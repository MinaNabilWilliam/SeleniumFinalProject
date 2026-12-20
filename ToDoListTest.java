
package com.webdriveruniversity.tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.interactions.Actions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import java.time.Duration;

public class ToDoListTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        driver.get(
            "https://www.webdriveruniversity.com/To-Do-List/index.html"
        );
    }

    // TC04: Add a new task
    @Test
    void testAddTask() {

        WebElement input = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[placeholder='Add new todo']")
            )
        );

        String task = "Study Selenium";

        input.sendKeys(task);
        input.sendKeys(Keys.ENTER);

        Assertions.assertTrue(
            driver.findElement(By.tagName("body"))
                  .getText().contains(task)
        );
    }

    // TC05: Mark a task as completed
    @Test
    void testCompleteTask() {

        WebElement task = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(.,'Go to potion class')]")
            )
        );

        task.click();

        Assertions.assertTrue(
            task.getAttribute("class").contains("completed")
            || task.getAttribute("style") != null
        );
    }

    // TC06: Delete a task
    @Test
    public void testDeleteTask() {

        WebElement input = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[placeholder='Add new todo']")
            )
        );

        input.sendKeys("Buy new robes");
        input.sendKeys(Keys.ENTER);

        WebElement task = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[contains(.,'Buy new robes')]")
            )
        );

        // Move mouse over the task to show delete icon
        Actions actions = new Actions(driver);
        actions.moveToElement(task).perform();

        // Wait for delete icon inside this task
        WebElement deleteIcon = wait.until(
            ExpectedConditions.elementToBeClickable(
                task.findElement(By.cssSelector("i"))
            )
        );

        deleteIcon.click();

        // Verify task was deleted
        wait.until(
            ExpectedConditions.invisibilityOf(task)
        );

     // Wait until the task disappears from the page
        wait.until(ExpectedConditions.invisibilityOf(task));

        // Verify that the task is no longer displayed
        assertFalse(task.isDisplayed());    }
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
