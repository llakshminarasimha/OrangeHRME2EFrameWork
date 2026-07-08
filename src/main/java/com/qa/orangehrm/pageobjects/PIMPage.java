package com.qa.orangehrm.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage extends BasePage{
	private By addbtn = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']");
	private By fntf = By.name("firstName");
	private By mntf = By.name("middleName");
	private By lntf = By.name("lastName");
	private By save_btn = By.xpath("//button[@type='submit']"); 

	public PIMPage(WebDriver driver) {
		super(driver);
	}
	public void clickonAddEmp() {
		ea.doClick(addbtn);
	}
	public void createEmp(String fn,String mn,String ln ) {
		ea.doEnterValue(fn, fntf);
		ea.doEnterValue(mn, mntf);
		ea.doEnterValue(ln, lntf);
		ea.doClick(save_btn);
	}

}
