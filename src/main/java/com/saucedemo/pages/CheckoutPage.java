package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    // Locators
    By checkoutButton = By.id("checkout");
    By firstName      = By.id("first-name");
    By lastName       = By.id("last-name");
    By zipCode        = By.id("postal-code");
    By continueButton = By.id("continue");
    By finishButton   = By.id("finish");
    By successMessage = By.cssSelector("[data-test='complete-header']");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public void enterFirstName(String firstName) {
        driver.findElement(this.firstName).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(this.lastName).sendKeys(lastName);
    }

    public void enterZipCode(String zipCode) {
        driver.findElement(this.zipCode).sendKeys(zipCode);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }

	
}