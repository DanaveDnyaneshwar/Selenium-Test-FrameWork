package com.oranageHRM.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static Map<Long, WebDriver> drivermap = new HashMap();

	//*************************************Initialize the Extent Report

	public synchronized static ExtentReports getReporter() {
		if (extent == null) {
			String reportPath = System.getProperty("user.dir") + "/src/test/resources/ExtentReport/ExtentRepordt.html";
			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
			spark.config().setReportName("Autmation Test Report");
			spark.config().setDocumentTitle("OrangeHRM Report");
			spark.config().setTheme(Theme.DARK);
			 extent =new ExtentReports();
			 extent.attachReporter(spark);
			// Adding System Info
			extent.setSystemInfo("Operating System", System.getProperty("os.name"));
			extent.setSystemInfo("Java Version", System.getProperty("java.version"));
			extent.setSystemInfo("User Name", System.getProperty("user.name"));
		}
		return extent;
	}

	// Start the test
	public synchronized static ExtentTest startTest(String testname) {

		ExtentTest extentTest = getReporter().createTest(testname);
		test.set(extentTest);
		return extentTest;

	}

	// ****************************************End a test
	public synchronized static void endTest() {
		getReporter().flush();

	}

	// *********************Get CuurentThread's test
	public synchronized static ExtentTest gettest() {

		return test.get();
	}

	//************************* Method to get the name of the current test

	public static String getTestName() {

		ExtentTest currentTest = gettest();
		if (currentTest != null) {

			return currentTest.getModel().getName();
		} else {
			return "No test currently active foe the this thread";

		}
	}
//*******************************************Log the step

	public static void logStep(String logMessage) {
		gettest().info(logMessage);

	}

//***************************Log a step validation with screen shot 
	public static void logStepWithScreenShot(WebDriver driver, String logmessage, String screenShotMessge) {
		gettest().pass(logmessage);
		// ScreenShot method
		attachScrrenShot(driver,screenShotMessge);
		
	}
	
	//***************************Log a step validation for API
		public static void logStepValidationForAPI(String logmessage) {
			gettest().pass(logmessage);
			// ScreenShot method
			//attachScrrenShot(driver,screenShotMessge);
			
		}

	// Log Failure
	public static void logFailure(WebDriver driver, String logmessage, String screenShotMessge) {
		String colorMesssge= String.format("<span style ='color:red;'>%s</span>", logmessage);
		gettest().fail(colorMesssge);
		attachScrrenShot(driver,screenShotMessge);
	}
	
	// Log Failure for API
		public static void logFailureAPI(String logmessage) {
			String colorMesssge= String.format("<span style ='color:red;'>%s</span>", logmessage);
			gettest().fail(colorMesssge);
			//attachScrrenShot(driver,screenShotMessge);
		}

//***********************************Take ScreenShot With Date And Time

	public synchronized static String takeScreenShot(WebDriver driver, String ScreenShotName) {
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		// Format date Time for file Name
		String timestamp = new SimpleDateFormat("yyyy-mm=dd_hh-mm-ss").format(new Date());

		// Saving the Screen shot to file
		String despath = System.getProperty("user.dir") + "/src/test/resources/ExtentReport/screenshots/"
				+ ScreenShotName + "_" + timestamp + ".png";
		File FinlaPath = new File(despath);
		try {
			FileUtils.copyFile(src, FinlaPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		// ***Convert screenshot to Base64 for embedding in the report
		String base64Format = ConverttoBase64(src);
		return base64Format;
	}

	// ***************************Convert Screenshot to Base64 Format

	public static String ConverttoBase64(File ScreenShotFile) {
		String base64Format = "";
		// Read the file content into a byte array
		try {
			byte[] fileContent = FileUtils.readFileToByteArray(ScreenShotFile);
			base64Format = Base64.getEncoder().encodeToString(fileContent);
		} catch (IOException e) {
			e.printStackTrace();
		}
		// Convert the byte array to Base64 String
		return base64Format;

	}

	// ***********************************attach screenshot to report using Base64

	public synchronized static void attachScrrenShot(WebDriver driver, String message) {

		try {
			String ScreenShotBase64 = takeScreenShot(driver, getTestName());
			gettest().info(message,com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenShotBase64).build());
		} catch (Exception e) {
			gettest().fail("Failed to attach the screenshot:"+message);
			e.printStackTrace();
		}
	
	}

	//*********************************************Log a Skip
	public static void logSkip(String logmessage) {
		String colorMesssge= String.format("<span style ='color:orange;'>%s</span>", logmessage);

		gettest().skip(colorMesssge);

	}

//*********************************************Register WebDriver for current thread
	public static void registerDriver(WebDriver driver) {

		drivermap.put(Thread.currentThread().getId(), driver);
	}
}
