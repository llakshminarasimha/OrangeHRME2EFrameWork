package com.qa.orangehrm.basetest;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.qa.orangehrm.configreader.ConfigReader;
import com.qa.orangehrm.driverfactory.DriverManager;
import com.qa.orangehrm.pageobjects.DashboardPage;
import com.qa.orangehrm.pageobjects.LoginPage;
import com.qa.orangehrm.pageobjects.PIMPage;
import com.qa.orangehrm.pageobjects.RecruitmentPage;
import com.qa.orangehrm.utilities.DriverMethods;


public class BaseTest {
	protected WebDriver driver;
	protected DriverManager dm;
 	protected DriverMethods dms;
	protected DashboardPage dbg;
	protected RecruitmentPage rp;
	protected PIMPage pp;
	protected LoginPage lp;
	protected String Usern;
	protected String passw;
	
	@BeforeMethod
	
	public void launchBrowser() throws Exception{
		dm = new DriverManager();
		
	String Browser = ConfigReader.getProperty("browser");
	String Url = ConfigReader.getProperty("url");
	Usern = ConfigReader.getProperty("username");
	passw = ConfigReader.getProperty("password");
	driver = dm.initbrowser(Browser);
	dms = new DriverMethods(driver);
	dms.maximizebrowser();
	dms.openurl(Url);
	lp = new LoginPage(driver);
	
	}
	
	@AfterMethod
	public void terminateBrowser() {
	if(dbg!=null) {
		dbg.doLogout();
	}
	dms.closealltabs();
 }
}
