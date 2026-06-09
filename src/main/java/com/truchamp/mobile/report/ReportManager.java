package com.truchamp.mobile.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ReportManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    private ReportManager() {}

    /**
     * Initialize ExtentReports with a Spark HTML reporter saved under target/reports.
     */
    public static void initReports() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/target/reports/ExtentReport.html";
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("Mobile Automation Test Report");
            sparkReporter.config().setReportName("Truchamp Mobile Framework");
            sparkReporter.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Environment", System.getProperty("env", "dev"));
        }
    }

    /** Flush the report to disk. */
    public static void flushReports() {
        if (extent != null) {
            extent.flush();
        }
    }

    /** Create and store a test instance for the current thread. */
    public static ExtentTest startTest(String testName) {
        ExtentTest test = extent.createTest(testName);
        testThread.set(test);
        return test;
    }

    /** Get the current thread's test instance. */
    public static ExtentTest getInstance() {
        return testThread.get();
    }

    /** Remove the test reference for the current thread. */
    public static void removeTest() {
        testThread.remove();
    }

    /** Shortcut to log a passed step. */
    public static void pass(String stepName) {
        ExtentTest test = getInstance();
        if (test != null) {
            test.pass(stepName);
        }
    }

    /** Shortcut to log a failed step with optional screenshot bytes. */
    public static void fail(String stepName, byte[] screenshot) {
        ExtentTest test = getInstance();
        if (test != null) {
            if (screenshot != null) {
                test.fail(stepName, com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(
                        java.util.Base64.getEncoder().encodeToString(screenshot)).build());
            } else {
                test.fail(stepName);
            }
        }
    }

    public static void fail(String stepName) {
        fail(stepName, null);
    }
}
