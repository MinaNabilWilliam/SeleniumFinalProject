
package com.webdriveruniversity.tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ButtonsTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(
            "https://webdriveruniversity.com/Click-Buttons/index.html"
        );
    }

    // TC01: Verify WebElement button click
    @Test
    void testWebElementClick() {

        driver.findElement(By.id("button1")).click();

        Assertions.assertTrue(
            driver.getPageSource().contains("Congratulations!")
        );
    }

    // TC02: Verify JavaScript button click
    @Test
    void testJavaScriptClick() {

        driver.findElement(By.id("button2")).click();

        Assertions.assertTrue(
            driver.getPageSource().contains("Congratulations!")
        );
    }

    // TC03: Verify Action button click
    @Test
    void testActionClick() {

        driver.findElement(By.id("button3")).click();

        Assertions.assertTrue(
            driver.getPageSource().contains("Congratulations!")
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
