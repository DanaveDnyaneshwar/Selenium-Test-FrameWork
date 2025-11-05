package com.oranageHRM.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.oranageHRM.base.BaseClass;

import com.oranageHRM.actiondriver.ActionDirver;

public class Loginpage {
ActionDirver actiondriver;
	
	//define locators using By Class
	private  By userNameField = By.name("username");
	private  By Password = By.cssSelector("input[type ='password']");
	private  By LoginButton = By.xpath("//button[text()=' Login ']");
    private  By ErrorMessage = By.xpath("//p[text()='Invalid credentials']");
	//private  By userNameField = By.xpath("")
	//private  By userNameField = By.xpath("")
    
    //to initalise the actiondriver object by passing webdriver instance
  /*  public Loginpage(WebDriver dirver) {
    	
    	this.actiondriver =new ActionDirver(dirver);
    	
    }
    */
 public Loginpage(WebDriver dirver) {
    //	BaseClass.getActionDriver();
    	this.actiondriver = BaseClass.getActionDriver();
 }
  //method to perform login
    public void login(String username, String password) {
    	actiondriver.enterValue(userNameField, username);
    	actiondriver.enterValue(Password, password);
    	actiondriver.clcik(LoginButton);
    }
   
    // method to check if error message is displayed
    public boolean iserrmessageDisplyed() {
    	return actiondriver.isDisplayed(ErrorMessage); 	
    }
  
    // merhod to get error msg from text'
    public String getErrormessgae() {
    	return actiondriver.getText(ErrorMessage);
    }
    
    //verify if error is correct
    public boolean verifyerrormessage(String expectedError) {
    	return actiondriver.comparetext(ErrorMessage,expectedError);
    		
    }
    
    
    
}
