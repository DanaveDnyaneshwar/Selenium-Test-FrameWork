package com.oranageHRM.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;

import com.oranageHRM.actiondriver.ActionDirver;
import com.oranageHRM.utility.ExtentManager;
import com.oranageHRM.utility.LoggerManager;

public class BaseClass {

	protected static Properties prop;

	// protected static WebDriver dirver;
	// private static ActionDirver actiondriver;
	private static ThreadLocal<WebDriver> dirver = new ThreadLocal<>();
	private static ThreadLocal<ActionDirver> actiondriver = new ThreadLocal<>();
	protected ThreadLocal<SoftAssert> softassert = ThreadLocal.withInitial(SoftAssert::new);

	// getter method for soft assertion
	public SoftAssert getSoftAssert() {

		return softassert.get();
	}

	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);

	@BeforeSuite
	public void laodconfig() throws IOException {
		// Load Proprties file
		prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") +"/src/main/resources/Config.properties");
		prop.load(fis);
		logger.info("Config.properties file loaded");

		// Start the Extent Report
		// ExtentManager.getReporter(); ----This has been implemented in TestListner
		// Class
	}

	public void launchBrowser() {
		String browser = prop.getProperty("browser");

		if (browser.equalsIgnoreCase("Chrome")) {
			// create ChromeOptions
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless"); // Run Chrome in headless mode
			options.addArguments("--disable-gpu"); // Disable GPU for headless mode
			options.addArguments("--disable-notification"); // Disable browser notification
			options.addArguments("--no-sandbox"); // required for CI environments
			options.addArguments("--disable-dev-shn-usage"); // required for CI environments
			// dirver = new ChromeDriver();
			dirver.set(new ChromeDriver(options)); // New Changes as per thread local
			ExtentManager.registerDriver(getDriver());
			logger.info("ChromDriver instance is created");

		} else if (browser.equalsIgnoreCase("firefox")) {
			// dirver = new FirefoxDriver();
			dirver.set(new FirefoxDriver()); // New Changes as per thread local
			ExtentManager.registerDriver(getDriver());
			logger.info("FirefoxDriver instance is created");

		} else if (browser.equalsIgnoreCase("Edge")) {
			// dirver = new EdgeDriver();
			dirver.set(new EdgeDriver()); // New Changes as per thread local
			ExtentManager.registerDriver(getDriver());
			logger.info("EdgeDriver instance is created");

		}

		else {
			throw new IllegalArgumentException("Broweser not found" + browser);

		}
	}

	public void ConfigureBrowser() {
		// Implict awati
		int implicitwait = Integer.parseInt(prop.getProperty("implicitwait"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitwait));
		// Driver maximize
		dirver.get().manage().window().maximize();
		logger.info("Configure Broweser");
		// URL
		getDriver().get(prop.getProperty("url"));
		logger.info("Configure Broweser URL");

	}

	@BeforeMethod
	public synchronized void setup() throws IOException {
		launchBrowser();
		ConfigureBrowser();
		staticwait(1);
		logger.info("WebDriver Initialized and browser Maximize");
		logger.trace("Trace Messsage");
		logger.error("This is Error Message");
		logger.debug("This is Debug Message");
		logger.fatal("This is Fatal Message");
		logger.warn("This is warn Message");

		/*
		 * // Initialize theactiondriver only once if (actiondriver == null) {
		 * actiondriver = new ActionDirver(dirver);
		 * logger.info("ActionDriver instance is created "+Thread.currentThread().getId(
		 * ));
		 * 
		 * }
		 */
		// Initialize the action driver for the current thread
		actiondriver.set(new ActionDirver(getDriver())); // New Changes as per thread local
		logger.info("ActionDriver Initialize for thread " + Thread.currentThread().getId());
	}

	/*
	 * public WebDriver getDriver() { return dirver;
	 * 
	 * }
	 */
	public static WebDriver getDriver() {

		if (dirver.get() == null) { // New Changes as per thread local

			System.out.println("WebDriver instance is not initialized");
			throw new IllegalStateException("WebDriver Not inialised  ");
		}
		return dirver.get();
	}

	public static ActionDirver getActionDriver() {

		if (actiondriver.get() == null) {

			System.out.println("ActionDriver instance is not initialized ");
			throw new IllegalStateException("WebDriver Not inialised");
		}
		return actiondriver.get();
	}

	public void setDriver(ThreadLocal<WebDriver> dirver) {
		this.dirver = dirver;
	}

	// static wai =t for pause
	public void staticwait(int seconds) {

		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}

	// getter method
	public static Properties getProp() {
		return prop;
	}

	@AfterMethod
	public void teardown() {
		if (getDriver() != null) {

			getDriver().quit();

		}
		logger.info("ActionDriver instance is closed");
		dirver.remove();
		actiondriver.remove();
		// dirver = null;
		// actiondriver = null;
		// ExtentManager.endTest(); ----This has been implemented in TestListner Class
	}
}
