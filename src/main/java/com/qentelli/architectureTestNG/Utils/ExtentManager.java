package com.qentelli.architectureTestNG.Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if(extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "reports/ExtentReport.html");

            spark.config().setReportName(
                    "Automation Test Report");

            spark.config().setDocumentTitle(
                    "SauceDemo Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo(
                    "Tester",
                    "Varshitha");

            extent.setSystemInfo(
                    "Environment",
                    "QA");
        }

        return extent;
    }
}