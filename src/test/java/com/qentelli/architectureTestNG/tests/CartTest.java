package com.qentelli.architectureTestNG.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.architectureTestNG.Base.BaseTest;
import com.qentelli.architectureTestNG.Pages.CartPage;
import com.qentelli.architectureTestNG.Pages.LoginPage;
import com.qentelli.architectureTestNG.Pages.ProductPage;
import com.qentelli.architectureTestNG.Utils.ExcelReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CartTest extends BaseTest {

    private static final Logger log =
            LogManager.getLogger(CartTest.class);

    @Test
    public void verifyCartFunctionality() {

        Object[][] data =
                ExcelReader.getExcelData(
                        "LoginTestData.xlsx",
                        "LoginData");

        String username =
                data[0][0].toString();

        String password =
                data[0][1].toString();

        LoginPage login =
                new LoginPage(driver);

        ProductPage product =
                new ProductPage(driver);

        CartPage cart =
                new CartPage(driver);

        log.info(
                "===== Cart Test Started =====");

        log.info(
                "Logging into application with user : "
                        + username);

        login.login(
                username,
                password);

        log.info(
                "Login completed successfully");

        log.info(
                "Adding products to cart");

        product.addTwoProducts();

        log.info(
                "Products added successfully");

        log.info(
                "Opening cart page");

        product.openCart();

        int beforeRemove =
                cart.getCartItemsCount();

        log.info(
                "Cart count before remove : "
                        + beforeRemove);

        Assert.assertEquals(
                beforeRemove,
                2,
                "Cart count before remove mismatch");

        log.info(
                "Removing one product from cart");

        cart.removeOneItem();

        int afterRemove =
                cart.getCartItemsCount();

        log.info(
                "Cart count after remove : "
                        + afterRemove);

        Assert.assertEquals(
                afterRemove,
                1,
                "Cart count after remove mismatch");

        log.info(
                "Cart functionality assertion passed");

        log.info(
                "===== Cart Test Completed =====");
    }
}