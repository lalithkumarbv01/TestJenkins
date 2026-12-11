package com.practice.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.practice.base.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Writes reports/ExtentReport.html. Failed tests get a screenshot embedded in the
 * report (base64), so the single HTML file can be e-mailed on its own.
 */
public class ExtentReportListener implements ISuiteListener, ITestListener {

    private static final Path REPORT_FILE =
            Paths.get(System.getProperty("user.dir"), "reports", "ExtentReport.html");

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onStart(ISuite suite) {
        try {
            Files.createDirectories(REPORT_FILE.getParent());
        } catch (IOException e) {
            throw new UncheckedIOException("Could not create the reports folder", e);
        }
        ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_FILE.toString());
        spark.config().setDocumentTitle("Automation Execution Report");
        spark.config().setReportName(suite.getName());
        spark.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Headless", System.getProperty("headless", "false"));
        extent.setSystemInfo("Executed by", System.getenv().getOrDefault("BUILD_TAG", System.getProperty("user.name")));
    }

    @Override
    public void onFinish(ISuite suite) {
        if (extent != null) {
            extent.flush();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String description = result.getMethod().getDescription();
        ExtentTest test = extent.createTest(result.getMethod().getMethodName(),
                description == null ? "" : description);
        test.assignCategory(result.getTestClass().getRealClass().getSimpleName());
        TEST.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = TEST.get();
        test.fail(result.getThrowable());
        WebDriver driver = DriverFactory.getDriver();
        if (driver instanceof TakesScreenshot screenshotDriver) {
            String base64 = screenshotDriver.getScreenshotAs(OutputType.BASE64);
            test.fail("Screenshot at failure",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().skip(result.getThrowable() == null ? "Test skipped" : result.getThrowable().getMessage());
    }
}
