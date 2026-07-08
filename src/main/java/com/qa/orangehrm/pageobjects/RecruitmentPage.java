package com.qa.orangehrm.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RecruitmentPage extends BasePage{
	private By candidatetab = By.xpath("//a[.='Candidates']");
	private By Add_button = By.xpath("(//button[@type='button'])[5]");
	private By fntf = By.name("firstName");
	private By mntf = By.name("middleName");
	private By lntf = By.name("lastName");
	private By email = By.xpath("(//input[@placeholder='Type here'])[1]");
	private By consent_btn = By.xpath("//span[@class='oxd-checkbox-input oxd-checkbox-input--active --label-right oxd-checkbox-input']");
	private By save_btn = By.xpath("//button[@type='submit']");
	public RecruitmentPage(WebDriver driver) {
		super(driver);
	}
	public void clickonCandidates() {
		ea.doClick(candidatetab);
	}
	public void clickonAddButton() {
		ea.doClick(Add_button);
	}
		public void addCandidateDetails(String fname,String mname,String lname,String mail) {
			ea.doEnterValue(fname, fntf);
			ea.doEnterValue(mname, mntf);
			ea.doEnterValue(lname, lntf);
			ea.doEnterValue(mail, email);
			ea.doClick(consent_btn);
			ea.doClick(save_btn);
 }
	}
	

