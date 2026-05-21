package com.qentelli.architectureTestNG.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.architectureTestNG.Base.BaseTest;
import com.qentelli.architectureTestNG.Pages.CartPage;
import com.qentelli.architectureTestNG.Pages.CheckoutPage;
import com.qentelli.architectureTestNG.Pages.LoginPage;
import com.qentelli.architectureTestNG.Pages.ProductPage;
import com.qentelli.architectureTestNG.Utils.ExcelReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CheckoutTest extends BaseTest {

    private static final Logger log =LogManager.getLogger(CheckoutTest.class);

    @Test
    public void verifyCheckoutFlow() {

        Object[][] data =ExcelReader.getExcelData(
                        "LoginTestData.xlsx",
                        "LoginData");

        String username =data[0][0].toString();

        String password =data[0][1].toString();

        LoginPage login =new LoginPage(driver);

        ProductPage product = new ProductPage(driver);

        CartPage cart =new CartPage(driver);

        CheckoutPage checkout =new CheckoutPage(driver);

        log.info("===== Checkout Test Started =====");

        log.info("Logging into application with user : "
                        + username);

        login.login(username,password);

        log.info("Login completed successfully");

        product.addTwoProducts();

        log.info(
                "Products added successfully");

        product.openCart();

        log.info("Proceeding to checkout");

        cart.clickCheckout();

        log.info("Entering checkout details");

        checkout.enterCheckoutDetails(
                "Varshitha",
                "Dommeti",
                "534275");

        log.info("Checkout details entered successfully");


        checkout.continueCheckout();

        log.info("Finishing checkout");

        checkout.finishCheckout();

        String success =checkout.getSuccessMessage();

        log.info("Success Message : "+ success);

        Assert.assertTrue(
                success.contains("Thank you"),
                "Checkout success message mismatch");

        log.info(
                "===== Checkout Test Completed =====");
    }
}