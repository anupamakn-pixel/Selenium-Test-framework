package com.orangeHRM.base;

import java.awt.Dimension;
import java.io.FileInputStream;
import java.io.IOException;

import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;

import com.orangeHRM.actionDriver.ActionDriverClass;
import com.orangeHRM.utilities.ExtentManager;
import com.orangeHRM.utilities.LoggerManager;

public class BaseClass {
	protected static Properties prop;
	// protected static WebDriver driver;
	// private static ActionDriverClass actionDriver;

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<ActionDriverClass> actionDriver = new ThreadLocal<>();
	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);

	protected ThreadLocal<SoftAssert> softAssert = ThreadLocal.withInitial(SoftAssert::new);// ---lambda expression

	public SoftAssert getSoftAssert() {
		return softAssert.get();
	}

	// “Each thread will have its own copy of the driver, even though the variable
	// is declared static in the class.”
	// ThreadLocal wraps that single reference and hands each thread its own
	// isolated value.
	// used for parallel testing

	@BeforeSuite
//Load the configuration file
	public void loadConfig() throws IOException {

		prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/resource/config.properties");
		prop.load(fis);
		logger.info("config.properties file loaded");
//Start the Extent Report
		// ExtentManager.getReporter();---this has been mentored in testlistener

	}

	@BeforeMethod
	public synchronized void setup() throws IOException {

		System.out.println("Setting up WebDriver for" + this.getClass().getSimpleName());
		loadConfig();
		launchBrowser();
		configureBrowser();
		staticWait(2);
		logger.info("WebDriver initialized and browser  maximized");
		logger.trace("Trace Message");
		logger.error("Error message");
		logger.warn("warn messaage");
		logger.debug("Debug message");
		logger.fatal("fatal message");

//		//initialize the actiondriver only once
//		if(actionDriver==null) {
//			
//		actionDriver=new ActionDriverClass(driver);
//		logger.info("actionDriver instance is created");
//			
//		}
		// initialize ActionDriver for the current thread
		actionDriver.set(new ActionDriverClass(getDriver()));
		logger.info("ActionDriver is initialized for thread" + Thread.currentThread().getId());
	}

//initialize the webdriver based on browser defined in  config
	private synchronized void launchBrowser() {

		String browser = prop.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			// create ChromeOptions
			ChromeOptions options = new ChromeOptions();
//			options.addArguments("--headless");// run chrome in headless mode
//			//options.addArguments("--window-size=1920,1080");//Set Windows size
//			options.addArguments("--disable-gpu");
//			//options.addArguments("--width=1920");
//			//options.addArguments("--height=1080");
//			
//			options.addArguments("--disable-notifications");
//			options.addArguments("--no-sandbox");// required for some CI environment
//			options.addArguments("--disable-dev-shm-usage");// Resolve issues in resource

			// driver = new ChromeDriver();
			driver.set(new ChromeDriver());// new changes as per Thread
			
			ExtentManager.registerDriver(getDriver());
			logger.info("chrome driver instance is created");
			getDriver().manage().window().setSize(new org.openqa.selenium.Dimension(1920, 1080));
		} else if (browser.equalsIgnoreCase("firefox")) {
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("--headless");// run chrome in headless mode
			options.addArguments("--disable-gpu");
			// options.addArguments("--window-size=1920,1080");//Set Windows size
			options.addArguments("--disable-notifications");
			options.addArguments("--no-sandbox");// required for some CI environment
			options.addArguments("--disable-dev-shm-usage");// Resolve issues in resource

			// driver = new FirefoxDriver();
			driver.set(new FirefoxDriver(options));
			ExtentManager.registerDriver(getDriver());
			logger.info("ff driver instance is created");
		} else {
			throw new IllegalArgumentException("browser not supported");

		}
	}

// configure browser settings such as implicit wait,maximize browser and
// navigate to the URL
//implicit wait or global wait-applicable to all the elements
	private void configureBrowser() {

		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

//maximize the driver
		driver.get().manage().window().maximize();

//Navigatet to Url
		try {
			driver.get().get(prop.getProperty("url"));
		} catch (Exception e) {
			System.out.println("Failed to navigate to URL" + e.getMessage());
		}

	}

	@AfterMethod
	public synchronized void tearDown() {
		if (driver.get() != null) {
			try {
				driver.get().quit();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				System.out.println("unable to quit the driver" + e.getMessage());

			}
		}
		logger.info("WebDriver instance is closed");

		driver.remove();
		actionDriver.remove();
//driver=null;
//actionDriver=null;
		// ExtentManager.endTest();---this has been mentored in test listener
	}

//	// Driver getter method
//	public WebDriver getDriver() {
//		return driver;
//	}
	// Driver getter method

	public static WebDriver getDriver() {
		if (driver.get() == null) {
			System.out.println("Webdriver instance is not created");
			throw new IllegalStateException("Webdriver instance is not created");

		}
		return driver.get();
	}
	// ActionDriver getter method

	public static ActionDriverClass getactionDriver() {
		if (actionDriver.get() == null) {
			System.out.println("Actiondriver instance is not created");
			throw new IllegalStateException("Actiondriver instance is not created");

		}
		return actionDriver.get();
	}

	// Driver setter method
	public void setDriver(ThreadLocal<WebDriver> driver) {
		BaseClass.driver = driver;
	}

	// getter method for prop
	public static Properties getProp() {
		return prop;
	}

	// quit will close all the browser sessions

	// wait for elements to display in slow
	public void staticWait(int seconds) {

		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));

	}
}
