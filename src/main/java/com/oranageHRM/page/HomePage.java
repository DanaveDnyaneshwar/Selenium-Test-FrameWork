package com.oranageHRM.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.oranageHRM.actiondriver.ActionDirver;
import com.oranageHRM.base.BaseClass;

public class HomePage {
	ActionDirver actiondriver;
	// define locators using By Class
	private By AdminTab = By.xpath("//span[text()='Admin']");
	private By UserIdButton = By.className("oxd-userdropdown-name");
	private By LogoutButton = By.xpath("//a[text()='Logout']");
	private By OrgangeHRMLogo = By.xpath("//div[@class='oxd-brand-banner']");
	private By PimTab = By.xpath("//span[text()='PIM']");
	private By EmpSearch = By.xpath("//div[@class='oxd-grid-4 orangehrm-full-width-grid']//div[1]//div[1]//div[2]//div[1]//div[1]//input[1]");
	private By SearchBtn = By.xpath("//button[@type='submit']");
	private By EmpFistMiddleName = By.xpath("//div[@class='oxd-table-card']/div/div[3]");
	private By EmplastName = By.xpath("//div[@class='oxd-table-card']/div/div[4]");
	// to initalise the actiondriver object by passing webdriver instance
	/*
	 * public HomePage(WebDriver dirver) {
	 * 
	 * this.actiondriver =new ActionDirver(dirver); }
	 */

	public HomePage(WebDriver dirver) {
		// BaseClass.getActionDriver();
		this.actiondriver = BaseClass.getActionDriver();
	}

	// method to verify if admin tb=ab is visible
	public boolean isAdminTabVisible() {
		return actiondriver.isDisplayed(AdminTab);
	}

	// method
	public boolean verifyOrangeHRMLogo() {
		return actiondriver.isDisplayed(OrgangeHRMLogo);
	}

	// perform logout button
	public void logout() {
		actiondriver.clcik(UserIdButton);
		actiondriver.clcik(LogoutButton);

	}

	// method to navigate to PIM tab

	public void clickOnPIMTab() {
		actiondriver.clcik(PimTab);
	}

	public void employeeSerach(String value) {
		actiondriver.enterValue(EmpSearch, value);
		actiondriver.clcik(SearchBtn);
		actiondriver.scrolltoElement(EmpFistMiddleName);
	}

	// Verify employee first and middle name
	public boolean vErifyFistAndMiddleName(String EmployeefistandmiddlenameFrmDB) {
		return actiondriver.comparetext(EmpFistMiddleName, EmployeefistandmiddlenameFrmDB);

	}

	// Verify employee last name
	public boolean vErifyLastName(String EmployeeLastNameFrmDB) {
		return actiondriver.comparetext(EmplastName, EmployeeLastNameFrmDB);

	}

}
