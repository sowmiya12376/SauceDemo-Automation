package com.saucedemo.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports getReportInstance() {

        // Step 1 — create the printer (HTML file)
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/TestReport.html");

        // Step 2 — create the company (main report)
        ExtentReports extent = new ExtentReports();

        // Step 3 — connect them
        extent.attachReporter(spark);

        // Step 4 — give it back
        return extent;
    }
}