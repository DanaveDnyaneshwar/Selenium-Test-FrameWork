package com.oranageHRM.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.oranageHRM.utility.ApiUtility;
import com.oranageHRM.utility.ExtentManager;
import com.oranageHRM.utility.RetryAnalyzer;

import io.restassured.response.Response;

public class ApiTest {

	//@Test(retryAnalyzer = RetryAnalyzer.class)
	@Test
	public void vErifyGetUserAPI() {
		//Step 1: Define API EndPoint
		String endPoint = "https://jsonplaceholder.typicode.com/users/1";
		ExtentManager.logStep("API EndPOint:"+endPoint);
		
		//Step2 Send GET Request
		ExtentManager.logStep("Sending GET Request to the API");
		Response response = ApiUtility.sendGetRequest(endPoint);
		
		// step 3 Validate the status code 
		ExtentManager.logStep("API Response status code");
		boolean isstausecodeValid = ApiUtility.validateStatusCode(response, 200);
		Assert.assertTrue(isstausecodeValid,"Status code is not as Expected");
		
		if(isstausecodeValid)
		{
			ExtentManager.logStepValidationForAPI("Status Code Validation Passed");
		}
		else {
			ExtentManager.logFailureAPI("Status Code Validation Failed!!");
		}
		
		//Step4: Validate user name
		ExtentManager.logStep("Validating response body for username");
		String userName = ApiUtility.getJsonValue(response, "username");
		boolean isUserNameValid ="Bret".equals(userName);
		Assert.assertTrue(isUserNameValid,"User is not Valid");
		if(isUserNameValid) {
			ExtentManager.logStepValidationForAPI("User Name Vaalidation Passed");
		}
		
		else {
			ExtentManager.logFailureAPI("User Name Vaalidation Failed!!");
		}
		//Step4: Validate Email
				ExtentManager.logStep("Validating response body for email");
				String userEmail = ApiUtility.getJsonValue(response, "email");
				boolean isemailValid ="Bret".equals(userEmail);
				Assert.assertTrue(isUserNameValid,"userEmail is not Valid");
				if(isUserNameValid) {
					ExtentManager.logStepValidationForAPI("userEmail Vaalidation Passed");
				}
				
				else {
					ExtentManager.logFailureAPI("userEmail Vaalidation Failed!!");
				}
	}
}
