package com.orangeHRM.listeners;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.IConfigurationAnnotation;
import org.testng.annotations.IDataProviderAnnotation;
import org.testng.annotations.IFactoryAnnotation;
import org.testng.annotations.IListenersAnnotation;
import org.testng.annotations.ITestAnnotation;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.utilities.ExtentManager;
import com.orangeHRM.utilities.RetryAnalyser;

public class TestListener implements ITestListener,IAnnotationTransformer{
	
	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyser.class);
	}
	
//Trigerreed when a test starts
@Override
public void onTestStart(ITestResult result) {
	String testName=result.getMethod().getMethodName();
	//start logging in extent report
	ExtentManager.startTest(testName);
	ExtentManager.logStep("Test started:"+testName);
}
//Trigerred when a test succeeds
@Override
public void onTestSuccess(ITestResult result) {
		String testName= result.getMethod().getMethodName();
		if(!result.getTestClass().getName().toLowerCase().contains("api")) {
		
		ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Test Passed Successfully","Test End:"+ testName+" ✔Test Passed");
}else {ExtentManager.logStepValidationForAPI("Test End:"+ testName+" ✔Test Passed");}
	
}
//Trigerred when test fails
@Override
public void onTestFailure(ITestResult result) {
	String testName= result.getMethod().getMethodName();
	String failureMessage=result.getThrowable().getMessage();
	ExtentManager.logStep(failureMessage);
	if(!result.getTestClass().getName().toLowerCase().contains("api")) {
		ExtentManager.logFailure(BaseClass.getDriver(), "Test Failed!", "Test End:"+testName+"❌ Test failed");	
	}else {
		ExtentManager.logFailureAPI( "Test End:"+testName+"❌ Test failed");
	}
	
	
}
//Trigerred when a test skips
@Override
public void onTestSkipped(ITestResult result) {
	String testName= result.getMethod().getMethodName();
ExtentManager.logSkip("Test Skipped"+testName);	
}
//Trigerred when a suite starts
@Override
public void onStart(ITestContext context) {
	// initialize the extent reports
	ExtentManager.getReporter();
}
//Trigerred when a suite ends
@Override
public void onFinish(ITestContext context) {
	// flush the extent reports
	ExtentManager.endTest();
}}

