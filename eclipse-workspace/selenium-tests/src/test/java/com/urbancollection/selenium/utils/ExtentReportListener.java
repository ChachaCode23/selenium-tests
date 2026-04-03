package com.urbancollection.selenium.utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = ExtentReportManager.getInstance()
                .createTest(result.getMethod().getMethodName(),
                        result.getMethod().getDescription());
        ExtentReportManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.getTest().log(Status.PASS, "Prueba PASADA: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();
        test.log(Status.FAIL, "Prueba FALLIDA: " + result.getName());
        test.log(Status.FAIL, "Causa: " + result.getThrowable().getMessage());

        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            BaseTest baseTest = (BaseTest) instance;
            if (baseTest.driver != null) {
                String screenshotPath = ScreenshotUtil.capture(
                        baseTest.driver,
                        result.getName() + "_FAILED"
                );
                if (screenshotPath != null) {
                    try {
                        test.addScreenCaptureFromPath(screenshotPath,
                                "Screenshot del fallo: " + result.getName());
                    } catch (Exception e) {
                        System.err.println("No se pudo adjuntar screenshot: " + e.getMessage());
                    }
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest().log(Status.SKIP, "Prueba SALTADA: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flush();
    }
}