package com.shopease.Shopease;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsTest extends BaseTest {

    @Test
    public void verifyProductsDisplayed() {

        driver.get(baseUrl + "products.html");

        int productCount = driver.findElements(
                By.cssSelector(".product-card")).size();

        Assert.assertTrue(productCount > 0,
                "Products are not displayed");
    }

}
