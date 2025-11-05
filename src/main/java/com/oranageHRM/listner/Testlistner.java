package com.oranageHRM.listner;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.oranageHRM.base.BaseClass;
import com.oranageHRM.utility.ExtentManager;
import com.oranageHRM.utility.RetryAnalyzer;

public class Testlistner implements ITestListener ,IAnnotationTransformer {

	
	//Triggered when a test start
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		//Start logging in extent Reports
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test Started: "+testName);
	}

	//To retry 
	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}

	//Triggered when a test successed 
	@Override
	public void onTestSuccess(ITestResult result) {
		
		String testName = result.getMethod().getMethodName();
		//Added from line no 26 for API 
		if(!result.getTestClass().getName().toLowerCase().contains("api")) {
			ExtentManager.logStepWithScreenShot(BaseClass.getDriver(), "Test Pass Successfully", "Test End: "+testName +" *Test Passed");
                  }
		else
		ExtentManager.logStepValidationForAPI("Test End: "+testName +" *Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
	String testName = result.getMethod().getMethodName();
	String FailureMeassage = result.getThrowable().getMessage();
	ExtentManager.logStep(FailureMeassage);
	if(!result.getTestClass().getName().toLowerCase().contains("api")) {
	ExtentManager.logFailure(BaseClass.getDriver(), "Test Fail", "Test End: "+testName +" #Test Fail");
}
	else {
		ExtentManager.logFailureAPI("Test End: "+testName +" *Test Passed");
		
	}
	}

//Triggered when test Skip
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		
		ExtentManager.logSkip("Test Skipped "+testName);
	}

//Triggered when a suite starts

	@Override
	public void onStart(ITestContext context) {
		// Initialize the extent reports
		ExtentManager.getReporter();
	}

	// Triggered when the suite ends
	@Override
	public void onFinish(ITestContext context) {
		// Flush the Extent Reports
		ExtentManager.endTest();
	}

}
