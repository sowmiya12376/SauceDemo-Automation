package com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.CartPage;

public class CartTest extends BaseTest {

    @Test(groups = {"regression"})
    public void testAddToCart() throws InterruptedException {
        // Step 1 - Login first
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        Thread.sleep(3000);

        // Step 2 - Add item to cart
        CartPage cartPage = new CartPage(driver);
        cartPage.addToCart();
        Thread.sleep(5000);

        // Step 3 - Verify cart count is 1
        Assert.assertEquals(cartPage.getCartCount(), "1");
    }
}