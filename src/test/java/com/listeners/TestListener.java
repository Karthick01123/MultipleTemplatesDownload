package com.listeners;

import java.util.Arrays;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import com.base.BaseClass;

import com.utilities.ExtentManager;

public class TestListener
extends BaseClass
implements ITestListener {

    ExtentReports extent =
            ExtentManager.getReport();

    ExtentTest test;

    @Override
    public void onStart(
            ITestContext context) {

        System.out.println(
        "TEST EXECUTION STARTED");
    }

    @Override
    public void onTestStart(
            ITestResult result) {


    	test = extent.createTest(
    	        result.getMethod().getMethodName()
    	        + " - "
    	        + Arrays.toString(
    	        result.getParameters()));
    	System.out.println(
    			"TEST STARTED : "
    			+ result.getMethod().getMethodName()
    			+ " - "
    			+ Arrays.toString(
    			result.getParameters()));
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        test.log(
                Status.PASS,
                "TEST PASSED");
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        test.log(
                Status.FAIL,
                result.getThrowable());

        String path = null;

        try {

            path = takeScreenShot();

            if(path != null &&
               !path.isEmpty()) {

                test.addScreenCaptureFromPath(path);
            }
        }

        catch(Exception e) {

            System.out.println(
            "Screenshot capture failed");
        }
    }

    @Override
    public void onTestSkipped(
            ITestResult result) {

        test.log(
                Status.SKIP,
                "TEST SKIPPED");
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();

        System.out.println(
        "TEST EXECUTION COMPLETED");
    }
}