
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
void testDeleteTask() {

    String taskName = "Delete Selenium Task";

    WebElement input = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("input[placeholder='Add new todo']")
        )
    );

    input.sendKeys(taskName);
    input.sendKeys(Keys.ENTER);

    By taskLocator = By.xpath(
        "//li[contains(.,'" + taskName + "')]"
    );

    WebElement task = wait.until(
        ExpectedConditions.visibilityOfElementLocated(taskLocator)
    );

    new Actions(driver).moveToElement(task).perform();

    WebElement deleteIcon = task.findElement(By.cssSelector("i"));

    wait.until(
        ExpectedConditions.elementToBeClickable(deleteIcon)
    );

    deleteIcon.click();

    wait.until(
        ExpectedConditions.invisibilityOfElementLocated(taskLocator)
    );

    Assertions.assertTrue(
        driver.findElements(taskLocator).isEmpty()
    );
}

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
