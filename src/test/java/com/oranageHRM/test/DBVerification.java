package com.oranageHRM.test;

import java.sql.SQLException;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.oranageHRM.base.BaseClass;
import com.oranageHRM.page.HomePage;
import com.oranageHRM.page.Loginpage;
import com.oranageHRM.utility.DBConnection;
import com.oranageHRM.utility.DataProviders;
import com.oranageHRM.utility.ExtentManager;

public class DBVerification extends BaseClass {

	private Loginpage loginpage;
	private HomePage Homepage;

	@BeforeMethod
	public void setupPages() {
		loginpage = new Loginpage(getDriver());
		Homepage = new HomePage(getDriver());
	}

	@Test(dataProvider = "EmpVerification", dataProviderClass = DataProviders.class)
	public void vErifEmployeeNameFromDB(String emp_ID, String Emp_Name) throws SQLException {
		
		SoftAssert softAssert = new SoftAssert();
		
		ExtentManager.logStep("Logging With Admin Credentials");
		loginpage.login(prop.getProperty("username"), prop.getProperty("password"));
		ExtentManager.logStep("Click on PIm Tab");
		Homepage.clickOnPIMTab();
		ExtentManager.logStep("Search Emp");
		
		
		Homepage.employeeSerach(Emp_Name);
		
		String Empoyee_Id = emp_ID;

		// Fetch the data into a map
		Map<String, String> employeeDetails = DBConnection.getEmployeeDeatlis(Empoyee_Id);
		String FirstName = employeeDetails.get("FirstName");
		String LastName = employeeDetails.get("LastName");
		String MiddleName = employeeDetails.get("LastName");

		//String EmpFirstAndMiddleName = FirstName;
		
		//logger.info("First Naame: "+EmpFirstAndMiddleName);
		String EmpFirstAndMiddleName = (FirstName + " " + MiddleName).trim();
		
		//validation for firstname
		
		ExtentManager.logStep("VeriFy the first and Middle Name");
		softAssert.assertTrue(Homepage.vErifyFistAndMiddleName(EmpFirstAndMiddleName),
				"First And Middle Name are Not matching");
		
		//validation for last name
		ExtentManager.logStep("VeriFy the Employee Last Name");
		softAssert.assertTrue(Homepage.vErifyLastName(LastName), "Last Name IS Not matching");
		ExtentManager.logStep("DB Validation Completed");
		
		softAssert.assertAll();

	}

}
