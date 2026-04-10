package com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class ProductsTest extends BaseTest {
	@Test(groups = {"smoke", "regression"})
	public void testProductsPageTitle() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.enterUsername("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickLogin();
		ProductsPage productsPage = new ProductsPage(driver);
		Assert.assertEquals(productsPage.getProductsTitle(), "Products");

	}
	
		
	}


