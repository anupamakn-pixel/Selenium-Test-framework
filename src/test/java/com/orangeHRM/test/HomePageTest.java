package com.orangeHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangeHRM.base.BaseClass;
import com.orangeHRM.pages.HomePage;
import com.orangeHRM.pages.LoginPage;
import com.orangeHRM.utilities.DataProviders;
import com.orangeHRM.utilities.ExtentManager;

public class HomePageTest extends BaseClass {

    LoginPage loginPage;
    HomePage homePage;

    @BeforeMethod
    public void setUpPages() {
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
    }

    @Test(dataProvider="ValidTestdata",dataProviderClass=DataProviders.class)
    public void verifyAdminTabVisibleTest(String username,String password) {
        //ExtentManager.startTest("Home Page - Verify Admin Tab");---this has been mentored in listener
        ExtentManager.logStep("Navigating to Login Page and entering credentials");

        loginPage.login(username, password);

        ExtentManager.logStep("Verifying Admin Tab is visible on Home Page");
        Assert.assertTrue(homePage.isAdminTabVisible(), "Admin Tab is not visible after login");

        ExtentManager.logStep("Validation successful, Admin Tab is visible");

        // Perform Logout
        ExtentManager.logStep("Logging out from application");
        homePage.logout();

        staticWait(2);
    }
}
