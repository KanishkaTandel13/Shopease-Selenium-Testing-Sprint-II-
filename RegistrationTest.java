package com.shopease.Shopease;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test
    public void validRegistration() {

        driver.get(baseUrl + "register.html");

        driver.findElement(By.id("name")).sendKeys("Test User");
        driver.findElement(By.id("email")).sendKeys("abc123");
        driver.findElement(By.id("password")).sendKeys("Test123");
        driver.findElement(By.id("confirmPassword")).sendKeys("Test123");

        driver.findElement(By.id("registerForm")).submit();

        String message = driver.findElement(By.id("registerMessage")).getText();

        Assert.assertFalse(message.isEmpty(),
                "Registration message not displayed");
    }

    @Test
    public void emptyRegistration() {

        driver.get(baseUrl + "register.html");

        driver.findElement(By.id("registerForm")).submit();

        WebElement message = driver.findElement(By.id("registerMessage"));

        Assert.assertTrue(message.getText().isEmpty(),
                "Empty registration validation not displayed");
    }

    @Test
    public void duplicateEmailRegistration() {

        driver.get(baseUrl + "register.html");

        String email = "duplicate@example.com";

        driver.findElement(By.id("name")).sendKeys("First User");
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys("Test123");
        driver.findElement(By.id("confirmPassword")).sendKeys("Test123");

        driver.findElement(By.id("registerForm")).submit();

        driver.get(baseUrl + "register.html");

        driver.findElement(By.id("name")).sendKeys("Second User");
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys("Test123");
        driver.findElement(By.id("confirmPassword")).sendKeys("Test123");

        driver.findElement(By.id("registerForm")).submit();

        String message = driver.findElement(By.id("registerMessage")).getText();

        Assert.assertFalse(message.isEmpty(),
                "Duplicate email validation not displayed");
    }

    @Test
    public void passwordMismatch() {

        driver.get(baseUrl + "register.html");

        driver.findElement(By.id("name")).sendKeys("Test User");
        driver.findElement(By.id("email")).sendKeys("mismatch@example.com");
        driver.findElement(By.id("password")).sendKeys("Test123");
        driver.findElement(By.id("confirmPassword")).sendKeys("Wrong123");

        driver.findElement(By.id("registerForm")).submit();

        String message = driver.findElement(By.id("registerMessage")).getText();

        Assert.assertFalse(message.isEmpty(),
                "Password mismatch validation not displayed");
    }
}
