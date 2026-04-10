package com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test(groups = {"regression"})
    public void testEndToEndCheckout() throws InterruptedException {

        // Step 1 - Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        Thread.sleep(2000);

        // Step 2 - Add to cart
        CartPage cartPage = new CartPage(driver);
        cartPage.addToCart();
        Thread.sleep(2000);

        // Step 3 - Go to cart
        cartPage.clickCartIcon();
        Thread.sleep(4000);

        // Step 4 - Checkout
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickCheckout();
        Thread.sleep(4000);

        // Step 5 - Fill form
        checkoutPage.enterFirstName("John");
        checkoutPage.enterLastName("Doe");
        checkoutPage.enterZipCode("12345");
        checkoutPage.clickContinue();
        Thread.sleep(3000);

        // Step 6 - Finish
        checkoutPage.clickFinish();
        Thread.sleep(2000);

        // Step 7 - Verify
        Assert.assertEquals(checkoutPage.getSuccessMessage(),
            "Thank you for your order!");
    }
}