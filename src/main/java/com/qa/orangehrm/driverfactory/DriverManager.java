package com.qa.orangehrm.driverfactory;

import org.testng.Reporter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.qa.orangehrm.error.frameErrors;
import com.qa.orangehrm.frameworkException.FrameException;

public class DriverManager {
	ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	public WebDriver initbrowser(String browser) {
		switch(browser) {
		case "chrome":
			driver.set(new ChromeDriver());
			break;
		case "firefox":
			driver.set(new FirefoxDriver());
			break;
		case "edge":
			driver.set(new EdgeDriver());
			break;
			default:Reporter.log(browser+" "+frameErrors.errormsg,true);
			throw new FrameException(frameErrors.errormsg);
		}
		return getDriver();
	}
	public WebDriver getDriver() {
		return driver.get();
	}

}
