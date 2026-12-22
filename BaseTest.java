package com.registration.tests;

import java.nio.file.Paths;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    public static WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        String path = Paths.get("Registration.html")
                           .toAbsolutePath()
                           .toUri()
                           .toString();

        driver.get(path);
    }

    @AfterSuite
    public void tearDown() {

        if (driver != null) {

            driver.quit();

        }
    }
}
