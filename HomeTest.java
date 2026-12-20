package com.shopease.Shopease;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    @Test
    public void verifyHomePageTitle() {

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("ShopEase"),
                "Homepage title is incorrect");
    }

    @Test
    public void verifyHomePageURL() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("index.html"),
                "Homepage URL is incorrect");
    }
}

