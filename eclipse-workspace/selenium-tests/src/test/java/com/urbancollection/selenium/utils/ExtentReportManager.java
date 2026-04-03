package com.urbancollection.selenium.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testLocal = new ThreadLocal<>();

    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Urban Collection - Reporte de Pruebas Selenium");
            spark.config().setReportName("Resultados de Pruebas Automatizadas");
            spark.config().setEncoding("UTF-8");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Aplicación", "Urban Collection Ecommerce Admin");
            extent.setSystemInfo("URL Base", "http://localhost:8080");
            extent.setSystemInfo("Lenguaje", "Java");
            extent.setSystemInfo("Framework", "Selenium 4 + TestNG");
        }
        return extent;
    }

    public static void setTest(ExtentTest test) {
        testLocal.set(test);
    }

    public static ExtentTest getTest() {
        return testLocal.get();
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}