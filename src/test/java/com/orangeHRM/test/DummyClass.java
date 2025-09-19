package com.orangeHRM.test;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.utilities.ExtentManager;

public class DummyClass extends BaseClass
{
	@Test
	public void dummyTest() {
		//ExtentManager.startTest("Dummy Test1 Test");--this has been mentored in listener
		
 String title =getDriver().getTitle();
 ExtentManager.logStep("Verifying the title");
 ExtentManager.logStep("Verifying the title");
 assert title.equals("OrangeHRM"):"Test Failed-Title is not matching";
 System.out.println("Test passed-Title is matching");
 //ExtentManager.logSkip("This is skipped");
 throw new SkipException("Skiipping the test as part of testing");
	
}}
