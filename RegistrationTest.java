package com.registration.tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class RegistrationTest extends BaseTest {

    WebDriverWait wait;

    public void initializeWait() {

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );
    }

    // TC01: Successful Registration

    @Test(priority = 1)
    public void successfulRegistration() {

        initializeWait();

        driver.findElement(By.id("name"))
              .sendKeys("Gauri Sawant");

        driver.findElement(By.id("email"))
              .sendKeys("gauri@gmail.com");

        driver.findElement(By.id("message"))
              .sendKeys("Student Registration");

        driver.findElement(By.id("submitBtn"))
              .click();

        WebElement status = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("status")
            )
        );

        Assert.assertEquals(
            status.getText(),
            "Registration successful!"
        );

        System.out.println(
            "TC01: Registration successful"
        );
    }


    // TC02: Empty Name Validation

    @Test(priority = 2)
    public void emptyNameValidation() {

        initializeWait();

        driver.findElement(By.id("email"))
              .sendKeys("gauri@gmail.com");

        driver.findElement(By.id("message"))
              .sendKeys("Hello");

        driver.findElement(By.id("submitBtn"))
              .click();

        WebElement status = driver.findElement(
            By.id("status")
        );

        Assert.assertEquals(
            status.getText(),
            "Please enter your name"
        );

        System.out.println(
            "TC02: Empty name validation passed"
        );
    }


    // TC03: Invalid Email Validation

    @Test(priority = 3)
    public void invalidEmailValidation() {

        initializeWait();

        driver.findElement(By.id("name"))
              .sendKeys("Gauri");

        driver.findElement(By.id("email"))
              .sendKeys("gauri123");

        driver.findElement(By.id("message"))
              .sendKeys("Hello");

        driver.findElement(By.id("submitBtn"))
              .click();

        WebElement status = driver.findElement(
            By.id("status")
        );

        Assert.assertEquals(
            status.getText(),
            "Please enter a valid email"
        );

        System.out.println(
            "TC03: Invalid email validation passed"
        );
    }


    // TC04: Empty Message Validation

    @Test(priority = 4)
    public void emptyMessageValidation() {

        initializeWait();

        driver.findElement(By.id("name"))
              .sendKeys("Gauri");

        driver.findElement(By.id("email"))
              .sendKeys("gauri@gmail.com");

        driver.findElement(By.id("submitBtn"))
              .click();

        WebElement status = driver.findElement(
            By.id("status")
        );

        Assert.assertEquals(
            status.getText(),
            "Please enter a message"
        );

        System.out.println(
            "TC04: Empty message validation passed"
        );
    }


    // TC05: Reset Form

    @Test(priority = 5)
    public void resetForm() {

        initializeWait();

        driver.findElement(By.id("name"))
              .sendKeys("Gauri");

        driver.findElement(By.id("email"))
              .sendKeys("gauri@gmail.com");

        driver.findElement(By.id("message"))
              .sendKeys("Hello");

        driver.findElement(By.id("resetBtn"))
              .click();

        String name = driver.findElement(
            By.id("name")
        ).getAttribute("value");

        String email = driver.findElement(
            By.id("email")
        ).getAttribute("value");

        String message = driver.findElement(
            By.id("message")
        ).getAttribute("value");

        Assert.assertEquals(name, "");

        Assert.assertEquals(email, "");

        Assert.assertEquals(message, "");

        System.out.println(
            "TC05: Reset button working successfully"
        );
    }

}
