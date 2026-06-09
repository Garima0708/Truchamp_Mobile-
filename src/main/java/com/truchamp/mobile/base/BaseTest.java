package com.truchamp.mobile.base;

import com.aventstack.extentreports.ExtentTest;
import com.truchamp.mobile.driver.DriverFactory;
import com.truchamp.mobile.report.ReportManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected ExtentTest test;

    @BeforeSuite(alwaysRun = true)
    public void setUpSuite() {
        ReportManager.initReports();
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        ReportManager.flushReports();
        DriverFactory.quitDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void afterEachTest(ITestResult result) {
        // Capture screenshot on failure and attach to report
        if (result.getStatus() == ITestResult.FAILURE) {
            try {
                byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                ReportManager.fail(result.getName(), screenshot);
            } catch (Exception e) {
                ReportManager.fail(result.getName() + " (screenshot failed)");
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ReportManager.pass(result.getName());
        }
        // Reset the test reference for the next method
        ReportManager.removeTest();
    }
}
