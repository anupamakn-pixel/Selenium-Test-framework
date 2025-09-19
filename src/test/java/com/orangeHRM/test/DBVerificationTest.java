package com.orangeHRM.test;

import java.util.Map;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.pages.HomePage;
import com.orangeHRM.pages.LoginPage;
import com.orangeHRM.utilities.DBConnection;
import com.orangeHRM.utilities.DataProviders;
import com.orangeHRM.utilities.ExtentManager;

public class DBVerificationTest extends BaseClass {
private LoginPage loginPage;
private HomePage homePage;


@BeforeMethod
public  void setupPages() {
	loginPage=new LoginPage(getDriver());
	homePage=new HomePage(getDriver());
}
@Test(dataProvider="emplVerification",dataProviderClass=DataProviders.class)
public void verifyEmployeeNameVerificationFromDB(String empID,String emplName) {
	
	SoftAssert softAssert=getSoftAssert();
	ExtentManager.logStep("logging with admin credentials");
	loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
	
	ExtentManager.logStep("clcik on PIM tab");
	homePage.clickOnPIMTab();
	
	ExtentManager.logStep("Search for employee");
	homePage.employeeSearch(emplName);
	
	ExtentManager.logStep("Get the Employee Name from DB");
	String employee_id=empID;
	
	//Fetch the data into a map
	
	Map<String,String> employeeDetails=DBConnection.getEmployeeDetails(employee_id);
	String emplFirstName=employeeDetails.get("firstName");
	String emplMiddleName=employeeDetails.get("middleName");
	String emplLastName=employeeDetails.get("lastName");
	
	String emplFirstAndMiddleName=(emplFirstName+" "+emplMiddleName).trim();
	
	ExtentManager.logStep("Verify the employe first and Middle name");
	System.out.println("Before name verification");
	softAssert.assertTrue(homePage.verifyEmployeeFirstAndMiddleName(emplFirstAndMiddleName),"First and Middle Name are not matching");
	System.out.println("After name verification"); 
	
	ExtentManager.logStep("verify the employee last name");
	softAssert.assertTrue(homePage.verifyEmployeeLastName(emplLastName));
	
	ExtentManager.logStep("DB validation completed");
	
	softAssert.assertAll();
}
}
