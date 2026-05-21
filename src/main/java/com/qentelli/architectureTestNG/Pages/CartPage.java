package com.qentelli.architectureTestNG.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.architectureTestNG.Utils.WaitUtils;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(xpath = "(//button[text()='Remove'])[1]")
    private WebElement removeButton;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public int getCartItemsCount() {

        return cartItems.size();
    }

    public void removeOneItem() {

        WaitUtils.waitForClickable(driver,
                removeButton)
                .click();
    }

    public void clickCheckout() {

        WaitUtils.waitForClickable(
                driver,
                checkoutButton)
                .click();
    }
}