package com.orangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.pages.HomePage;
import com.orangeHRM.pages.LoginPage;
import com.orangeHRM.utilities.DataProviders;
import com.orangeHRM.utilities.ExtentManager;


public class LoginPageTest extends BaseClass {
    LoginPage loginPage;
    HomePage homePage;

    @BeforeMethod
    public void setUpPages() {
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
    }

    @Test(dataProvider="ValidTestdata",dataProviderClass=DataProviders.class)
    public void verifyValidLoginTest(String username,String password) {
       //ExtentManager.startTest("Valid Login Test");---this has been mentored in listener--

        ExtentManager.logStep("Navigating to Login Page and entering username/password");
            loginPage.login(username, password);

            ExtentManager.logStep("Verifying Admin tab is visible");
            Assert.assertTrue(homePage.isAdminTabVisible(), "Admin tab should be visible after Login");

            ExtentManager.logStep("Validation successful");
            homePage.logout();
            ExtentManager.logStep("Logged out successfully");
        
            
        
    }

    @Test(dataProvider="invalidTestData",dataProviderClass=DataProviders.class)
    public void invalidLoginTest(String username,String password) {
    	ExtentManager.startTest("InValid Login Test");

        ExtentManager.logStep("Navigating to Login Page and entering username/password");
            loginPage.login(username, password);
String expectedErrorMessage="Invalid credentials";

            
            Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage), "Test Failed");

            ExtentManager.logStep("Validation successful");
            
    }
}
