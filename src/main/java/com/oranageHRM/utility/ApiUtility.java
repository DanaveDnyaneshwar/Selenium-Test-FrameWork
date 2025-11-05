package com.oranageHRM.utility;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiUtility {

	// method to send the GET request
	public static Response sendGetRequest(String endpoint) {
		return RestAssured.get(endpoint);
	}

	// method to send the Post request
	public static Response sendPostRequest(String endpoint, String Payload) {
		return RestAssured.given().header("Content-Type", "application/json").body(Payload).post();
	}

	// method to validate the response status
	public static boolean validateStatusCode(Response response, int statuscode) {

		return response.getStatusCode() == statuscode;

	}

	// method to extract the value from Jason response
	public static String getJsonValue(Response response, String value) {
			return response.jsonPath().getString(value);
			
		}

}
