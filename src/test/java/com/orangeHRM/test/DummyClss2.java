package com.orangeHRM.test;


	import org.testng.annotations.Test;

	import com.orangeHRM.base.BaseClass;
import com.orangeHRM.utilities.ExtentManager;

	public class DummyClss2 extends BaseClass
	{
		@Test
		public void dummyTest() {
			//ExtentManager.startTest("Dummy Test2 Test");--this has been mentored in listener
	 String title =getDriver().getTitle();
	 assert title.equals("OrangeHRM"):"Test Failed-Title is not matching";
	 System.out.println("Test passed-Title is matching");
	 ExtentManager.logStep("Validation is successful");
		
	}}


