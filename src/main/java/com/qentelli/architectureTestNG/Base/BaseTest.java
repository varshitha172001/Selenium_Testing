package com.qentelli.architectureTestNG.Base;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qentelli.architectureTestNG.Utils.ConfigReader;

public class BaseTest {

    private static final Logger log =
            LogManager.getLogger(BaseTest.class);

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        String browser =ConfigReader.getProperty("browser");

        if(browser.equalsIgnoreCase("edge")) {

            log.info("Browser launched");

            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
                                Integer.parseInt(ConfigReader.getProperty("implicitWait"))));

        String url =ConfigReader.getProperty("url");

        log.info("Opening URL : " + url);

        driver.get(url);
    }

    public WebDriver getDriver() {

        return driver;
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {

            log.info("Closing Browser");

            driver.quit();
        }
    }
}