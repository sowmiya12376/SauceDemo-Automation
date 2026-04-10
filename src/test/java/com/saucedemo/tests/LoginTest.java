package com.saucedemo.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import com.saucedemo.base.RetryAnalyzer;

public class LoginTest extends BaseTest {
	
	@Test(priority = 1,groups = {"smoke", "regression"},retryAnalyzer = RetryAnalyzer.class)
	public void testValidLogin() throws InterruptedException {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.enterUsername("standard_user");
		Thread.sleep(2000);
		loginPage.enterPassword("secret_sauce");
		Thread.sleep(2000);
		loginPage.clickLogin();
		Thread.sleep(2000);
		
		// Change this temporarily to make it fail
		// Change back to correct value
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
	}
	 @Test(priority = 2,groups = {"regression"})
	    public void testInvalidLogin() throws InterruptedException {
		 LoginPage loginPage = new LoginPage(driver);
		 Thread.sleep(2000);
		 loginPage.enterUsername("wrong_user");
		 Thread.sleep(2000);
		 loginPage.enterPassword("wrong_pass");
		 Thread.sleep(2000);
		 loginPage.clickLogin();
		 Thread.sleep(2000);
		 String error = loginPage.getErrorMessage();
		 Assert.assertTrue(error.contains("Username and password do not match"));
	        
	    }
	 @DataProvider(name = "loginData")
	 public Object[][] getLoginData() {
	     return new Object[][] {
	         {"standard_user", "secret_sauce", true},
	         {"locked_out_user", "secret_sauce", false},
	         {"wrong_user", "wrong_pass", false}
	     };
	 }
	 @Test(priority = 3,dataProvider = "loginData")
	 public void testLoginWithData(String username, String password, boolean expectedResult) {
	     LoginPage loginPage = new LoginPage(driver);
	     loginPage.enterUsername(username);
	     loginPage.enterPassword(password);
	     loginPage.clickLogin();
	     
	     if(expectedResult) {
	         Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
	     } else {
	         Assert.assertTrue(loginPage.getErrorMessage().length() > 0);
	     }
	 }

}