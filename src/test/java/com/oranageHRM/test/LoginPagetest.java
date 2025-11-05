package com.oranageHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.oranageHRM.base.BaseClass;
import com.oranageHRM.page.HomePage;
import com.oranageHRM.page.Loginpage;
import com.oranageHRM.utility.DataProviders;
import com.oranageHRM.utility.ExtentManager;

public class LoginPagetest extends BaseClass {
	private Loginpage loginpage;
	private HomePage Homepage;

	@BeforeMethod
	public void setupPages() {
		loginpage = new Loginpage(getDriver());
		Homepage = new HomePage(getDriver());

	}

	@Test(dataProvider ="validLoginData" ,dataProviderClass = DataProviders.class)
	public void verifyvalidLogintest(String username, String password) {
	//	ExtentManager.startTest("Valid Log Test");  ----This has been implemented in TestListner Class
		ExtentManager.logStep("Nvaigatiin to log in page and entering Username and Password");
		loginpage.login(username, password);
		ExtentManager.logStep("Verifying Admin tab is visible or not");
		Assert.assertTrue(Homepage.isAdminTabVisible(), "Admin should be visible");
		ExtentManager.logStep("Validation Succesull");

		Homepage.logout();
		ExtentManager.logStep("Logged Out...............................................................");
		staticwait(2);

	}

	@Test(dataProvider ="invalidLoginData" ,dataProviderClass = DataProviders.class)
	public void verifyInvalidLogintest(String username, String password) {
		//ExtentManager.startTest("InValid Log Test");  ----This has been implemented in TestListner Class
		ExtentManager.logStep("Nvaigatiin to log in page and entering Username and Password");
		loginpage.login(username, password);
		ExtentManager.logStep("Verifying Invalid Messgae.................");
		String expectedErrorMessgae = "Invalid Credentials";
		Assert.assertTrue(loginpage.verifyerrormessage(expectedErrorMessgae));
		ExtentManager.logStep("Validation Succesull");
		ExtentManager.logStep("Logged Out...............................................................");
	}

}
