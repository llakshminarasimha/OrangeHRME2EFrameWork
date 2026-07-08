package com.qa.orangehrm.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.orangehrm.basetest.BaseTest;
import com.qa.orangehrm.pageobjects.RecruitmentPage;
import com.qa.orangehrm.utilities.FakeData;

public class AddCandidateDetailsTest extends BaseTest{
	@BeforeMethod
	public void precondition() {
		dbg=lp.enterDeatils(Usern, passw);
		
	}
	@Test
	public void ClickModuleandEnterDetails() {
		rp = (RecruitmentPage) dbg.selectedModule("Recruitment");
		rp.clickonCandidates();
		rp.clickonAddButton();
		
		String firstname = FakeData.getFn();
		String middlename = FakeData.getMn();
		String lastname = FakeData.getLn();
		String email = FakeData.getEmail();
		
		rp.addCandidateDetails(firstname, middlename, lastname, email);
	}
	
	

}
