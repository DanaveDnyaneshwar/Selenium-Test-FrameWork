package com.oranageHRM.utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

	private int retryCount = 0;// Number of retries
	private static final int maxRetryCount = 2; // maximun no of reties

	@Override
	public boolean retry(ITestResult result) {
		if (retryCount < maxRetryCount) {

			retryCount++;
			return true; // Retry the test
		}
		return false;
	}

}
