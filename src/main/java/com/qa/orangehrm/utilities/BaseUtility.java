package com.qa.orangehrm.utilities;

import org.openqa.selenium.WebDriver;

public class BaseUtility {

    protected WebDriver driver;
    protected WaitsStratergy ws;
    public BaseUtility(WebDriver driver) {
    this.driver = driver;
    this.ws = new WaitsStratergy(driver);
    
    }
}