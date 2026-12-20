package com.shopease.Shopease;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void verifyProductInCart() {

        driver.get(baseUrl + "products.html");

        driver.findElement(By.cssSelector(".add-cart")).click();

        driver.get(baseUrl + "cart.html");

        int cartProducts = driver.findElements(
                By.cssSelector(".cart-item")).size();

        Assert.assertTrue(cartProducts > 0,
                "Product is not displayed in cart");
    }

    @Test
    public void removeProductFromCart() {

        driver.get(baseUrl + "products.html");

        driver.findElement(By.cssSelector(".add-cart")).click();

        driver.get(baseUrl + "cart.html");

        driver.findElement(By.cssSelector(".remove-btn")).click();

        int cartProducts = driver.findElements(
                By.cssSelector(".cart-item")).size();

        Assert.assertEquals(cartProducts, 0,
                "Product was not removed from cart");
    }

   
}
