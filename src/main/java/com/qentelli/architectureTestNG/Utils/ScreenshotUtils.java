package com.qentelli.architectureTestNG.Utils;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver,
            String fileName) {

        String path = "";

        try {

            File src =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(
                                    OutputType.FILE);

            String timestamp =
                    LocalDateTime.now()
                            .format(
                                    DateTimeFormatter.ofPattern(
                                            "yyyyMMdd_HHmmss"));

            String relativePath =
                    "screenshots/"
                            + fileName
                            + "_"
                            + timestamp
                            + ".png";

            File dest =
                    new File(relativePath);

            path = dest.getAbsolutePath();

            FileUtils.copyFile(src, dest);

            System.out.println(
                    "Screenshot Saved Successfully");

        } catch (IOException e) {

            System.out.println(
                    "Unable to Capture Screenshot");
        }

        return path;
    }
}