package com.orangeHRM.test;

import org.openqa.selenium.devtools.v136.fetch.model.AuthChallengeResponse.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangeHRM.utilities.ApiUtility;
import com.orangeHRM.utilities.ExtentManager;

public class ApiTest {
	@Test()
public void verifyGetUserAPI() {
	//Step1:Define API EndPoint
	String endPoint="https://jsonplaceholder.typicode.com/todos";
	ExtentManager.logStep("API Endpoint:"+endPoint);
	
	//Step2: Send GET Request
	ExtentManager.logStep("Sending GET Request to the API");
	io.restassured.response.Response response=ApiUtility.sendGetRequest(endPoint);
	
	//Step 3:validate status code
	ExtentManager.logStep("Validating API Response status code");
	boolean isStatusCodeValid=ApiUtility.validateStatusCode(response, 200);
	
	Assert.assertTrue(isStatusCodeValid,"Status Code is not as expected");
	
	if(isStatusCodeValid) {
		ExtentManager.logStepValidationForAPI("Status Code Validation Passed!" );
	}else {
		ExtentManager.logFailureAPI("Status Code Validation Failed!");
	}
	
//	//Step 4:validate title
//	ExtentManager.logStep("Validating response for the body for title");
//	String title=ApiUtility.getJsonValue(response, "userName");
//	boolean istitleValid="delectus aut autem".equals(title);
//	Assert.assertTrue(istitleValid,"title is not valid");
//	if(istitleValid) {
//		ExtentManager.logStepValidationForAPI("title validation Passed!");
//	}
//	else {
//		ExtentManager.logFailureAPI("title validation failed");
//	}
	
	
	
	}
	
}

