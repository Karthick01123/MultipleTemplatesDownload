package com.utilities;

import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getReport() {

        if(extent == null) {

            String reportPath =
            System.getProperty("user.dir")
            + "/reports/ExtentReport.html";

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                    reportPath);

            spark.config().setReportName(
            "Papirfly Automation Report");

            spark.config().setDocumentTitle(
            "Automation Test Results");

            extent = new ExtentReports();

            extent.attachReporter(spark);
        }

        return extent;
    }
}