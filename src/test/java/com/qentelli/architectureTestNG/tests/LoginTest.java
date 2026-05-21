package com.qentelli.architectureTestNG.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qentelli.architectureTestNG.Base.BaseTest;
import com.qentelli.architectureTestNG.Pages.LoginPage;
import com.qentelli.architectureTestNG.Utils.ExcelReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginTest extends BaseTest {

    private static final Logger log =
            LogManager.getLogger(LoginTest.class);

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return ExcelReader.getExcelData(
                "LoginTestData.xlsx",
                "LoginData");
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(
            String username,
            String password,
            String expectedResult) {

        LoginPage loginPage =
                new LoginPage(driver);

        log.info(
                "===== Login Test Started =====");

        log.info(
                "Trying login with username : "
                        + username);

        loginPage.login(username, password);

        log.info(
                "Username and password entered");

        boolean loginStatus =
                loginPage.isLoginSuccessful();

        if (expectedResult.equalsIgnoreCase("valid")) {

            log.info(
                    "Valid login expected");

            Assert.assertTrue(
                    loginStatus,
                    "Login failed for valid user : "
                            + username);

            log.info(
                    "Valid Login Assertion Passed");
        }

        else {

            log.info(
                    "Invalid login expected");

            Assert.assertFalse(
                    loginStatus,
                    "Invalid user logged in successfully : "
                            + username);

            String errorMessage =
                    loginPage.getErrorMessage();

            log.error(
                    "Login failed with message : "
                            + errorMessage);

            Assert.assertTrue(
                    errorMessage.contains(
                            "Epic sadface"),
                    "Expected error message not displayed");

            log.info(
                    "Invalid Login Assertion Passed");
        }

        log.info(
                "===== Login Test Completed =====");
    }
}