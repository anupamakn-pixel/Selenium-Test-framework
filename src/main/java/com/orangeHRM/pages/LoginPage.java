package com.orangeHRM.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangeHRM.actionDriver.ActionDriverClass;
import com.orangeHRM.base.BaseClass;

public class LoginPage {
private  ActionDriverClass actionDriver;



//Define locators using By class
  private By userNameField=By.name("username");
  private By passwordField=By.name("password");
  private By loginButton=By.xpath("//button[@type='submit']");
  private By errorMessage=By.xpath("//p[text()='Invalid credentials']");
  

  //initializing actionDriver using custom ActionDriverClass
  public LoginPage(WebDriver driver) {
 
	  //this.actionDriver=new ActionDriverClass(driver);instead of this see below
	  this.actionDriver=BaseClass.getactionDriver();
  }
	//Method to perform Login
	  public void login(String username,String password) {
		actionDriver.enterText(userNameField, username);  
		actionDriver.enterText(passwordField, password);
		actionDriver.click(loginButton);
		
	  }
	//Method to get the text from error message
	  public String getErrorMessageText() {
		  return actionDriver.getText(errorMessage);
		  
	  }
  //method to check if error message is displayed.
	  public boolean isErrorMessageDisplayed() {
		  return actionDriver.isDisplayed(errorMessage);
	  }
  //To verify error message is correct or not
	  public boolean verifyErrorMessage(String expectedError) {
		 return actionDriver.compareText(errorMessage, expectedError);
	  }

}
