package com.qentelli.architectureTestNG.Listeners;

import org.openqa.selenium.WebDriver;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.qentelli.architectureTestNG.Base.BaseTest;
import com.qentelli.architectureTestNG.Utils.ExtentManager;
import com.qentelli.architectureTestNG.Utils.ScreenshotUtils;

public class TestListeners implements ITestListener {

    ExtentReports extent =ExtentManager.getInstance();

    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test =extent.createTest(result.getName());
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        test.fail(
                result.getThrowable());

        try {

            Object currentClass =
                    result.getInstance();

            WebDriver driver =
                    ((BaseTest) currentClass)
                            .getDriver();

            if (driver != null) {

                String screenshotPath =
                        ScreenshotUtils.captureScreenshot(
                                driver,
                                result.getName());

                test.addScreenCaptureFromPath(
                        screenshotPath);

                System.out.println(
                        "Failure Screenshot Captured");
            }

        } catch (Exception e) {

            System.out.println(
                    "Unable to capture screenshot");
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");

        try {

            if(result.getName().equalsIgnoreCase(
                            "verifyCheckoutFlow")) {

                Object currentClass =result.getInstance();

                WebDriver driver =((BaseTest) currentClass)
                                .getDriver();

                if(driver != null) {

                    String screenshotPath =ScreenshotUtils.captureScreenshot(
                                    driver,
                                    "CheckoutSuccess");

                    test.addScreenCaptureFromPath(screenshotPath);

                    System.out.println("Checkout Success Screenshot Captured");
                }
            }

        } catch (Exception e) {

            System.out.println("Unable to capture checkout screenshot");
        }
    }

    @Override
    public void onStart(ITestContext context) {

        System.out.println("Execution Started");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();

        System.out.println("Execution Finished");
    }
}