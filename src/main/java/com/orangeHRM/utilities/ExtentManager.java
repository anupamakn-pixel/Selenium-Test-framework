package com.orangeHRM.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test=new ThreadLocal<>();
	private static Map<Long,WebDriver> driverMap=new HashMap<Long, WebDriver>();
	//Initialize the extent report
	
	public synchronized static ExtentReports getReporter() {
		if(extent==null) {
		String	reportPath=System.getProperty("user.dir")+"/Reports/ExtentReport.html";
		ExtentSparkReporter spark=new ExtentSparkReporter(reportPath);
		spark.config().setReportName("Automation Test Report");
		spark.config().setDocumentTitle("OrangeHRM Report");
		spark.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(spark);
		//Adding system info
		extent.setSystemInfo("Operating System", System.getProperty("os.name"));
		extent.setSystemInfo("Java Version", System.getProperty("java.version"));
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		
		}
		return extent;
	}
	
	//strt the test
	public synchronized static ExtentTest startTest(String testName) {
		ExtentTest extentTest=getReporter().createTest(testName);
		test.set(extentTest);
		return extentTest;
		
	}
	
	//End a test
	
	public synchronized static  void endTest() {
		getReporter().flush();
		
	}
	
	//get current thread's test
	
	public static ExtentTest getTest() {
		return test.get();
	}
	
	//method to get the name of the current test
	public static String getTestName() {
		ExtentTest currentTest=getTest();
		if(currentTest!=null) {
			currentTest.getModel().getName();
			
		}else {
			return"No test is currently active for this thread";
		}
		return null;
	}
	//log a step
	public static void logStep(String logMessage) {
		getTest().info(logMessage);
	}
	
	//log a step vlidation with screenshot
	public static void logStepWithScreenshot(WebDriver driver,String logMessage,String screenshotMessage)
	{getTest().pass(logMessage);
	//screenshotMethod
	attachScreenshot(driver,screenshotMessage);
	}
	
	//log a step vlidation forAPI
		public static void logStepValidationForAPI(String logMessage)
		{getTest().pass(logMessage);
		
		}
	
	
	
	//log a failure
	public static void logFailure(WebDriver driver,String logMessage,String screenshotMessage)
	{String colorMessage=String.format("<span style='color:red;'>%s</span>", logMessage);
		getTest().fail(colorMessage);
	//screenshot method
	attachScreenshot(driver,screenshotMessage);
	}
	
	//log a failure for API
	public static void logFailureAPI(String logMessage)
	{String colorMessage=String.format("<span style='color:red;'>%s</span>", logMessage);
		getTest().fail(colorMessage);
	
	}
	
	
	//log a skip
	public static void logSkip(String logMessage) {
		String colorMessage=String.format("<span style='color:orange;'>%s</span>", logMessage);
		getTest().skip(colorMessage);
	}
	//Takea screenshot with date and time int he file
	public synchronized static String takeScreenshot(WebDriver driver,String screenshotName) {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		//Format date and Time for file name
	String timeStamp	=new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
	//saving screenshot to a file
	String destPath=System.getProperty("user.dir")+"/screenshots/"+screenshotName+"_"+timeStamp+".png";
	File finalPath=new File(destPath);
	try {
		FileUtils.copyFile(src, finalPath);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	//Convert screenshot to Base64 for embedding in the report
	String base64Format="";
	return base64Format;
	
	}
	//Convert screenshot to base64 format
	public static String convertToBase64(File screenshotfile) {
		String base64Format="";
		//read the file content into a byte array
		try {
		byte[] fileContent=FileUtils.readFileToByteArray(screenshotfile);
		base64Format=Base64.getEncoder().encodeToString(fileContent);
		
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return base64Format;
		//Attach screenshot to report using base64
		
	}
	public static void attachScreenshot(WebDriver driver, String message) {
	    try {
	        String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
	        if (base64 != null && !base64.isEmpty()) {
	            getTest().info(message,
	               MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
	        } else {
	            getTest().warning("Screenshot not available for: " + message);
	        }
	    } catch (Exception e) {
	        getTest().fail("Failed to attach screenshot: " + e.getMessage());
	    }
	}
		
		
	
	
	
	
	//Register WebDriver fr Current thread
	public static void registerDriver(WebDriver driver) {
		driverMap.put(Thread.currentThread().getId(),driver);
	}

}
