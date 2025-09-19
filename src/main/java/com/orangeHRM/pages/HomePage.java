package com.orangeHRM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangeHRM.actionDriver.ActionDriverClass;
import com.orangeHRM.base.BaseClass;

public class HomePage {
    ActionDriverClass actionDriver;

    // Initializing actionDriver using custom ActionDriverClass
    public HomePage(WebDriver driver) {
        this.actionDriver = BaseClass.getactionDriver();
    }

    // Defining locators using By class
    private By adminTab = By.xpath("//span[text()='Admin']");
    private By logo = By.xpath("//img[@alt='client brand banner']");   // OrangeHRM logo
    private By userDropdown = By.xpath("//span[@class='oxd-userdropdown-tab']"); // profile menu
    private By logoutButton = By.xpath("//a[text()='Logout']");
    
    private  By pimTab=By.xpath("//span[text()='PIM']");
    private By employeeSearch=By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div/div/div/input");
    private By searchButton=By.xpath("//button[@type='submit']");
    private By emplFirstAndMiddleName=By.xpath("//div[@class='oxd-table-cell oxd-padding-cell']/following-sibling::div[2]");
    private By emplLastName=By.xpath("//div[@class='oxd-table-cell oxd-padding-cell']/following-sibling::div[3]");
    
    
    // Method to verify if Admin tab is visible
    public boolean isAdminTabVisible() {
        return actionDriver.isDisplayed(adminTab);
    }

    // Method to verify if Logo is visible
    public boolean isLogoVisible() {
        return actionDriver.isDisplayed(logo);
    }
    //Method to navigate to PIM tab
    public void clickOnPIMTab() {
    	actionDriver.click(pimTab);
    }
    
    //employee search
    public void employeeSearch(String value) {
    	actionDriver.enterText(employeeSearch, value);
    	actionDriver.click(searchButton);
    	actionDriver.scrollToElement(emplFirstAndMiddleName);
    }
//Verify employee first and middle name
    public boolean verifyEmployeeFirstAndMiddleName(String emplFirstAndMiddleNameFromDB) {
    	System.out.println(">>> Inside verifyEmployeeFirstAndMiddleName()");
    	return actionDriver.compareText(emplFirstAndMiddleName, emplFirstAndMiddleNameFromDB);
    }
    //Verify employee last aname
    public boolean verifyEmployeeLastName(String emplLastFromDB) {
    	return actionDriver.compareText(emplLastName, emplLastFromDB);
    
    
    }
    // Method to perform logout
    public void logout() {
        actionDriver.click(userDropdown);   // open dropdown first
        actionDriver.click(logoutButton);   // then click logout
    }
}
