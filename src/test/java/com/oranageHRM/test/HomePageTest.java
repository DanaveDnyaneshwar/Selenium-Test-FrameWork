package com.oranageHRM.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.oranageHRM.base.BaseClass;
import com.oranageHRM.page.HomePage;
import com.oranageHRM.page.Loginpage;
import com.oranageHRM.utility.DataProviders;
import com.oranageHRM.utility.ExtentManager;

public class HomePageTest extends BaseClass {

	private Loginpage loginpage;
	private HomePage Homepage;

	@BeforeMethod
	public void setupPages() {
		loginpage = new Loginpage(getDriver());
		Homepage = new HomePage(getDriver());
	}

	@Test(dataProvider ="validLoginData" ,dataProviderClass = DataProviders.class)
	public void verifyOrangeHRMLogo(String username1, String password1) {
		//ExtentManager.startTest("Logo test 23 Test");  ----This has been implemented in TestListner Class
		ExtentManager.logStep("Nvaigatiin to log in page and entering Username and Password");
		loginpage.login(username1, password1);
		ExtentManager.logStep("Verify logo is visible or not...");
		Assert.assertTrue(Homepage.verifyOrangeHRMLogo(), "OrnageHRmLogISVissible");
		ExtentManager.logStep("Validation Done");

		ExtentManager.logStep("Logged Out...............................................................");


	}

}
