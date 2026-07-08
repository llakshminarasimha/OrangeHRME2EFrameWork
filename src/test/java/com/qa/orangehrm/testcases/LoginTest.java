package com.qa.orangehrm.testcases;

import org.testng.annotations.Test;

import com.qa.orangehrm.basetest.BaseTest;


 class LoginTest extends BaseTest {
	@Test
	public void doLogin() {
		lp.enterDeatils(Usern, passw);
	}
	

}
