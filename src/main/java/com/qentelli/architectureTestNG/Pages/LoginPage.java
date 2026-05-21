package com.qentelli.architectureTestNG.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.architectureTestNG.Utils.WaitUtils;

public class LoginPage {

    private WebDriver driver;

    @FindBy(id = "user-name")
    private WebElement usernameTextBox;

    @FindBy(id = "password")
    private WebElement passwordTextBox;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(className = "title")
    private List<WebElement> productsTitle;

    @FindBy(css = "h3[data-test='error']")
    private List<WebElement> errorMessage;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {

        WaitUtils.waitForVisible(
                driver,
                usernameTextBox)
                .sendKeys(username);
    }

    public void enterPassword(String password) {

        WaitUtils.waitForVisible(
                driver,
                passwordTextBox)
                .sendKeys(password);
    }

    public void clickLoginButton() {

        WaitUtils.waitForClickable(
                driver,
                loginButton)
                .click();
    }

    public void login(
            String username,
            String password) {

        enterUsername(username);

        enterPassword(password);

        clickLoginButton();
    }

    public boolean isLoginSuccessful() {

        return productsTitle.size() > 0;
    }

    public boolean isErrorMessageDisplayed() {

        return errorMessage.size() > 0;
    }

    public String getErrorMessage() {

        if (errorMessage.size() > 0) {

            return errorMessage.get(0).getText();
        }

        return "No Error Message Found";
    }
}