
package com.webdriveruniversity.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactUsTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.webdriveruniversity.com/Contact-Us/contactus.html");
    }

    @Test
    void validContactForm() {

        driver.findElement(By.name("first_name")).sendKeys("Mina");

        driver.findElement(By.name("last_name")).sendKeys("Nabil");

        driver.findElement(By.name("email")).sendKeys("mina@test.com");

        driver.findElement(By.name("message")).sendKeys("This is a test message.");

        driver.findElement(By.cssSelector("input[type='submit']")).click();

        WebElement result = wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
            .visibilityOfElementLocated(By.tagName("h1"))
        );

        assertTrue(result.getText().contains("Thank You"));
       
        System.out.println("TC01 Passed");
    }
    
    

@Test
void invalidEmailTest() {

    driver.findElement(By.name("first_name")).sendKeys("Mina");

    driver.findElement(By.name("last_name")).sendKeys("Nabil");

    driver.findElement(By.name("email")).sendKeys("mina123");

    driver.findElement(By.name("message")).sendKeys("Testing invalid email");

    driver.findElement(By.cssSelector("input[type='submit']")).click();

    WebElement result = wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
        .visibilityOfElementLocated(By.tagName("body"))
    );

    assertTrue(result.getText().contains("Invalid email address"));

    System.out.println("TC02 Passed");
}




@Test
void emptyFieldsTest() {

    driver.findElement(By.cssSelector("input[type='submit']")).click();

    WebElement result = wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
        .visibilityOfElementLocated(By.tagName("body"))
    );

    assertTrue(result.getText().contains("Error: all fields are required"));

    System.out.println("TC03 Passed");
}


@Test
void emptyFirstNameTest() {

    driver.findElement(By.name("last_name")).sendKeys("Nabil");

    driver.findElement(By.name("email")).sendKeys("mina@test.com");

    driver.findElement(By.name("message")).sendKeys("Testing empty first name");

    driver.findElement(By.cssSelector("input[type='submit']")).click();


    WebElement result = wait.until(
           org.openqa.selenium.support.ui.ExpectedConditions
          .visibilityOfElementLocated(By.tagName("body"))
                                                                 );

            assertTrue(result.getText().contains("Error: all fields are required"));

                      System.out.println("TC04 Passed");

}




@Test
void emptyLastNameTest() {

    driver.findElement(By.name("first_name")).sendKeys("Mina");

    driver.findElement(By.name("email")).sendKeys("mina@test.com");

    driver.findElement(By.name("message")).sendKeys("Testing empty last name");

    driver.findElement(By.cssSelector("input[type='submit']")).click();

    WebElement result = wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
        .visibilityOfElementLocated(By.tagName("body"))
    );

    assertTrue(result.getText().contains("Error: all fields are required"));

    System.out.println("TC05 Passed");
}




@Test
void emptyCommentsTest() {

    driver.findElement(By.name("first_name")).sendKeys("Mina");

    driver.findElement(By.name("last_name")).sendKeys("Nabil");

    driver.findElement(By.name("email")).sendKeys("mina@test.com");

    driver.findElement(By.cssSelector("input[type='submit']")).click();

    WebElement result = wait.until(
        org.openqa.selenium.support.ui.ExpectedConditions
        .visibilityOfElementLocated(By.tagName("body"))
    );

    assertTrue(result.getText().contains("Error: all fields are required"));

    System.out.println("TC06 Passed");
}



@AfterEach
void tearDown() {
    if (driver != null) {
        driver.quit();
    }
  }
}
