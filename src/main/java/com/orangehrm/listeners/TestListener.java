package com.orangehrm.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;

public class TestListener implements ITestListener, IAnnotationTransformer {

	// Triggered when a suite ends
	@Override
	public void onFinish(ITestContext context) {
		ExtentManager.endTest();
	}

	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}

	// Triggered when a suite start
	@Override
	public void onStart(ITestContext context) {
		// Initialize the extent report
		ExtentManager.getReporter();
	}
//
//	// Triggered when a test failed
//	@Override
//	public void onTestFailure(ITestResult result) {
//		String testName = result.getMethod().getMethodName();
//		String failureMessage = result.getThrowable().getMessage();
//		ExtentManager.logFailure(BaseClass.getDriver(), testName, testName);
//		ExtentManager.logStep(failureMessage);
//		ExtentManager.logFailure(BaseClass.getDriver(), "Test Failed!", "Test End: " + testName + " - ❌ Test Failed");
//	}

	// Triggered when a Test Fails for API
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String failureMessage = result.getThrowable().getMessage();
		ExtentManager.logStep(failureMessage);
		if(!result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logFailure(BaseClass.getDriver(), "Test Failed!", "Test End: " + testName + " - ❌ Test Failed");
		}
		else {
			ExtentManager.logFailureAPI("Test End: " + testName + " - ❌ Test Failed");
		}
	}

	// Triggered when a test skipped
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		ExtentManager.logSkip("Test Skipped " + testName);
	}

	// Triggered when a test starts
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		// starts logging in extent report
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test Started: " + testName);
	}

//	// Triggered when a test succeeds
//	@Override
//	public void onTestSuccess(ITestResult result) {
//		String testName = result.getMethod().getMethodName();
//		ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Test Passed Successfully",
//				"Test end:" + testName + "- ✔ Test Passed");
//	}

	// Triggered when a Test succeeds for API
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();

		if (!result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Test Passed Successfully!",
					"Test End: " + testName + " - ✔ Test Passed");
		} else {
			ExtentManager.logStepValidationForAPI("Test End: " + testName + " - ✔ Test Passed");
		}
     }

}
