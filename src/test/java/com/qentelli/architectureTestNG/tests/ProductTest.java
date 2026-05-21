package com.qentelli.architectureTestNG.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.architectureTestNG.Base.BaseTest;
import com.qentelli.architectureTestNG.Pages.LoginPage;
import com.qentelli.architectureTestNG.Pages.ProductPage;
import com.qentelli.architectureTestNG.Utils.ExcelReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ProductTest extends BaseTest {

    private static final Logger log =
            LogManager.getLogger(ProductTest.class);

    @Test
    public void verifyAddingProducts() {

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

        log.info(
                "===== Product Test Started =====");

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

        String count =
                product.getCartBadgeCount();

        log.info(
                "Cart Badge Count : "
                        + count);

        Assert.assertEquals(
                count,
                "2",
                "Cart badge count mismatch");

        log.info(
                "Cart badge assertion passed");

        log.info(
                "===== Product Test Completed =====");
    }
}