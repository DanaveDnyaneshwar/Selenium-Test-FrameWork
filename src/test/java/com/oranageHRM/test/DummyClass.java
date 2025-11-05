package com.oranageHRM.test;

import org.testng.SkipException;
import org.testng.annotations.Test;

import com.oranageHRM.base.BaseClass;
import com.oranageHRM.utility.ExtentManager;

public class DummyClass extends BaseClass {

	@Test
	public void dummytest() {
		//ExtentManager.startTest("dummy test");  ----This has been implemented in TestListner Class
		String titile = getDriver().getTitle();
		ExtentManager.logStep("Validation : tile is visible ");

		assert titile.equals("OrangeHRM") : " Test failed - title is not matching";

		System.out.println("title match ");
	//	ExtentManager.logSkip("this Case is Skip");
	//	throw new SkipException("Skipping the test as part of testing");
	}
}
