package com.shopease.Shopease;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {

        String email = "login@example.com";

        // Register a user first
        driver.get(baseUrl + "register.html");

        driver.findElement(By.id("name")).sendKeys("Login User");
        driver.findElement(By.id("email")).sendKeys();
        driver.findElement(By.id("password")).sendKeys("Test123");
        driver.findElement(By.id("confirmPassword")).sendKeys("Test1234");

        driver.findElement(By.id("registerForm")).submit();

        // Login using the registered account
        driver.get(baseUrl + "login.html");

        driver.findElement(By.id("loginEmail")).sendKeys(email);
        driver.findElement(By.id("loginPassword")).sendKeys("Test123");

        driver.findElement(By.id("loginForm")).submit();

        String message = driver.findElement(By.id("loginMessage")).getText();

        Assert.assertFalse(message.isEmpty(),
                "Login response not displayed");
    }

    @Test
    public void invalidLogin() {

        driver.get(baseUrl + "login.html");

        driver.findElement(By.id("loginEmail"))
                .sendKeys("wrong@example.com");

        driver.findElement(By.id("loginPassword"))
                .sendKeys("Wrong123");

        driver.findElement(By.id("loginForm")).submit();

        String message = driver.findElement(By.id("loginMessage")).getText();

        Assert.assertFalse(message.isEmpty(),
                "Invalid login message not displayed");
    }

    @Test
    public void emptyLogin() {

        driver.get(baseUrl + "login.html");

        driver.findElement(By.id("loginForm")).submit();

        String message = driver.findElement(By.id("loginMessage")).getText();

        Assert.assertFalse(message.isEmpty(),
                "Empty login validation not displayed");
    }
}
