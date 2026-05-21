package com.qentelli.architectureTestNG.Utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    public static WebElement waitForVisible(WebDriver driver,WebElement element) {

        int timeout =Integer.parseInt(ConfigReader.getProperty("explicitWait"));

        WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(timeout));

        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForClickable(WebDriver driver,WebElement element) {

        int timeout =Integer.parseInt(ConfigReader.getProperty("explicitWait"));

        WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(timeout));

        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}