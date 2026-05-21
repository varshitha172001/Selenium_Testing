package com.qentelli.architectureTestNG.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.architectureTestNG.Utils.WaitUtils;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath =
            "//button[contains(text(),'Add to cart')]")
    private List<WebElement> addToCartButtons;

    @FindBy(className =
            "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className =
            "shopping_cart_badge")
    private WebElement cartCount;

    public void addTwoProducts() {

        WaitUtils.waitForClickable(
                driver,
                addToCartButtons.get(0))
                .click();

        WaitUtils.waitForClickable(
                driver,
                addToCartButtons.get(1))
                .click();
    }

    public String getCartBadgeCount() {

        return WaitUtils.waitForVisible(
                driver,
                cartCount)
                .getText();
    }

    public void openCart() {

        WaitUtils.waitForClickable(
                driver,
                cartIcon)
                .click();
    }
}