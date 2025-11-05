 package com.oranageHRM.actiondriver;

import java.time.Duration;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.oranageHRM.base.BaseClass;
import com.oranageHRM.utility.ExtentManager;
import com.oranageHRM.utility.LoggerManager;

public class ActionDirver {
	private static WebDriver dirver;
	private static WebDriverWait wait;
	public static final Logger logger = BaseClass.logger;

	public ActionDirver(WebDriver dirver) {

		this.dirver = dirver;
		int timeout = Integer.parseInt(BaseClass.getProp().getProperty("wait.timeout"));
		this.wait = new WebDriverWait(dirver, Duration.ofSeconds(timeout));
		logger.info("Webdriver Instance Is Creaed");
	}
//***********************************************************************method to enter the field

	public void enterValue(By by, String Value) {
		try {
			applyBorder(by, "Green");
			waitForElementToVisible(by);
			dirver.findElement(by).clear();
			dirver.findElement(by).sendKeys(Value);
			logger.info("Value is enterd on" +" " +getElementDescription(by) +" ====> "+ Value);
		} catch (Exception e) {
			applyBorder(by, "Red");
			System.out.println("value Not enter" + e.getMessage());
			logger.error("Enable to enter Value");
		}

	}

// ***************************************************************method to click an element
	public void clcik(By by) {
 String elementdescription =getElementDescription(by);
		try {
			waitForElementToVisible(by);
			dirver.findElement(by).click();
			ExtentManager.logStep("clicked an element "+elementdescription );
			logger.info("Clicked an Element"+" " + elementdescription);
		} catch (Exception e) {
			System.out.println("Element not click" + e.getMessage());
			ExtentManager.logFailure(BaseClass.getDriver() , "clicked an element: ", elementdescription+" Unable to Click" );
			logger.error("Enable to Click an Element");
		}
	}

//*****************************************************methid to get test from an input field
	public String getText(By by) {
		try {
			waitForElementToVisible(by);
			return dirver.findElement(by).getText();
		} catch (Exception e) {
			logger.error("Element not get" + e.getMessage());
			return "";
		}
	}

	// ***************************************************method to compare two text
	public boolean comparetext(By by, String Expectedtext) {
		try {
			//applyBorder(by, "Green");
			waitForElementToVisible(by);
			String acutalText = dirver.findElement(by).getText();
			if (Expectedtext.equals(acutalText)) {
				applyBorder(by, "Green");
				logger.info("Value is matched" + acutalText);
				ExtentManager.logStepWithScreenShot(BaseClass.getDriver(),"Compare Text ","Text Verified Sucessfully ! "+acutalText+ " equals"+Expectedtext);
				return true;
			} else {
				applyBorder(by, "Red");
				logger.info("Value is not matched" + acutalText);
				ExtentManager.logFailure(BaseClass.getDriver(),"Text Comparasion Failed ","Text Verify unsucessful ! "+acutalText+ " equals"+Expectedtext);
				return false;
			}
		} catch (Exception e) {
			applyBorder(by, "Red");
			logger.error("Value is not matched" + e.getMessage());
			return false;
		}

	}

//***************************************************mehtod to check if an element is displayed
	public boolean isDisplayed(By by) {
		try {
			waitForElementToVisible(by);
			boolean isDisplayed = dirver.findElement(by).isDisplayed();

				applyBorder(by, "Green");
				logger.info("Element is Displayed"+" " +getElementDescription(by));
				ExtentManager.logStep("Element is displayed "+getElementDescription(by));
				ExtentManager.logStepWithScreenShot(BaseClass.getDriver(),"Element is Displayed","Element is Displayed : "+getElementDescription(by));

				return isDisplayed;
		}
			
		 catch (Exception e) {
			 applyBorder(by, "Red");
			logger.error("Elemeny not Dsiplsyed" + e.getMessage());
			ExtentManager.logFailure(BaseClass.getDriver(),"Element is not  displayed : ","Element is not Displayed"+getElementDescription(by));

			return false;
		}
	}
//**********************************************Scroll to element

	public void scrolltoElement(By by) {
		try {
			applyBorder(by, "Green");
			JavascriptExecutor js = (JavascriptExecutor) dirver;
			WebElement elemnet = dirver.findElement(by);
			js.executeScript("arguments[0].scrollIntoView(true)", elemnet);
		} catch (Exception e) {
			applyBorder(by, "Red");
			logger.error("unable to locate element " + e.getMessage());
		}

	}

// **************************************************Method to wait for page load
	public static void waitForPageLoad(int timeoutInSeconds) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeoutInSeconds)).until(WebDriver -> ((JavascriptExecutor) WebDriver)
					.executeScript("return document.readyState").equals("complete"));

			logger.info("Page Loaded Successfuly");
		} catch (Exception e) {
			logger.error("Page not Loaded Successfuly" + e.getMessage());
		}
	}

//*************************************************Method to wait until page is fully loaded
	public static void waitForPageLoad1(int timeoutInSeconds) {
		new WebDriverWait(dirver, Duration.ofSeconds(timeoutInSeconds))
				.until((ExpectedCondition<Boolean>) wd -> ((JavascriptExecutor) wd)
						.executeScript("return document.readyState").toString().equals("complete"));
	}

//*******************************************************wait for element to clickacble
	private void waitforElementtoBeClicable(By by) {

		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			logger.error("Elemeny not clicable" + e.getMessage());
		}
	}

//*********************************************************wait for Element
	private void waitForElementToVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			logger.error("Elemeny not visible" + e.getMessage());
			
		}

	}

	// **********************************ToGet the descriptiom of an element by
	// usining by locator

	public String getElementDescription(By Locator) {
		// Check for nulldriver or locator to avoid nullpointer excerption
		if (dirver == null)

			return "driver is null";

		if (Locator == null)

			return "Locator is null";
		// find the elemenet using the locator
		try {
			WebElement element = dirver.findElement(Locator);
			String name = element.getDomAttribute("name");
			String id = element.getDomAttribute("id");
			String text = element.getText();
			String ClassName = element.getDomAttribute("class");
			String PlaceHolder = element.getDomAttribute("placeholder");

			// return the descriptiom bsed on eleemnt attribute
			if (isNotEmpty(name)) {
				return "Element is Name" +" " +name;
			} else if (isNotEmpty(id)) {
				return "Element is id" +" " + id;
			} else if (isNotEmpty(text)) {
				return "Element text is" +" " + truncate(text, 50);
			}

			else if (isNotEmpty(ClassName)) {
				return "Class name is" + " " +ClassName;
			} else if (isNotEmpty(PlaceHolder)) {
				return "Element PlaceHolder Is" +" " + PlaceHolder;
			}
		} catch (Exception e) {
			logger.error("Enable to describe the element" + e.getMessage());
		}
		return "Enable to describe the element";
	}

//Utility method to check a string is not NUll or empty

	private boolean isNotEmpty(String Value) {

		return Value != null && !Value.isEmpty();

	}

	// utility method to truncate long string
	private String truncate(String value, int maxlenght) {
		if (value == null || value.length() <= maxlenght) {
			return value;

		}
		return value.substring(0, maxlenght) + "...";
	}
	
	//Utility Method to border an element
	public void applyBorder(By by , String Color) {
		try {
			//Locate the element
			WebElement element = dirver.findElement(by);
			
			//Apply the boarder
			
			String script = "arguments[0].style.border='3px solid "+Color+"'";
			JavascriptExecutor js = (JavascriptExecutor) dirver;
			js.executeScript(script, element);
			logger.info("Applied the border with color "+Color+ " to element "+ getElementDescription(by));
		} catch (Exception e) {
			logger.warn("Failed to apply the border to an element "+getElementDescription(by) );
		}
		
	}
	

}
