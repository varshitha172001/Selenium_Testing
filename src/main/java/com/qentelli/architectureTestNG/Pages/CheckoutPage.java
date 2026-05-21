package com.qentelli.architectureTestNG.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.architectureTestNG.Utils.WaitUtils;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "first-name")
    private WebElement firstName;

    @FindBy(id = "last-name")
    private WebElement lastName;

    @FindBy(id = "postal-code")
    private WebElement postalCode;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "complete-header")
    private WebElement successMessage;

    public void enterCheckoutDetails(
            String fname,
            String lname,
            String zip) {

        WaitUtils.waitForVisible(
                driver,
                firstName)
                .sendKeys(fname);

        lastName.sendKeys(lname);

        postalCode.sendKeys(zip);
    }

    public void continueCheckout() {

        WaitUtils.waitForClickable(
                driver,
                continueButton)
                .click();
    }

    public void finishCheckout() {

        WaitUtils.waitForClickable(
                driver,
                finishButton)
                .click();
    }

    public String getSuccessMessage() {

        return WaitUtils.waitForVisible(
                driver,
                successMessage)
                .getText();
    }
}