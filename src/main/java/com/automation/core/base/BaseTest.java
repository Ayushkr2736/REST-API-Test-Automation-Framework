package com.automation.core.base;

import com.automation.reports.ExtentReport;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class BaseTest {

    @BeforeSuite
    public void setUpSuite() {
        ExtentReport.initReports();
    }

    @AfterSuite
    public void tearDownSuite() {
        ExtentReport.flushReports();
    }

    @BeforeMethod
    public void setUp(Method method) {
        ExtentReport.createTest(method.getName());
    }

    @AfterMethod
    public void tearDown() {
        // Any cleanup if needed
    }
}
