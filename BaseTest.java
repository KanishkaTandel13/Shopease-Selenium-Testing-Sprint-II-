 package com.shopease.Shopease;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.AfterMethod;

public class BaseTest {

    protected WebDriver driver;

    protected String baseUrl = "https://kanishkatandel13.github.io/ShopEase-E-commerce-website/\r\n";
    		

    @BeforeMethod
    public void setUp() {
    	WebDriverManager.chromedriver().setup();
    	
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(baseUrl + "index.html");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
