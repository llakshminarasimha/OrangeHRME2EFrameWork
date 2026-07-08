package com.qa.orangehrm.utilities;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DriverMethods extends BaseUtility {
	public DriverMethods(WebDriver driver) {
		super(driver);
	}
public void openurl(String url) {
	driver.get(url);
}
public String printtitle() {
	return driver.getTitle();
}
public String printurl() {
	return driver.getCurrentUrl();
}
public String printsourcecode() {
	return driver.getPageSource();
}
public void closecurrenttab() {
	driver.close();
}
public void closealltabs() {
	driver.quit();
}
public void maximizebrowser() {
	driver.manage().window().maximize();
}
public void minimizebrowser() {
	driver.manage().window().minimize();
}
public void fullscreenbrowser() {
	driver.manage().window().fullscreen();
}
public void navigatetourl(String url) {
	driver.navigate().to(url);
}
public void getbackward() {
	driver.navigate().back();
}
public void getforward() {
	driver.navigate().forward();
}
public void dorefresh() {
	driver.navigate().refresh();
}
public String currentwinid() {
	return driver.getWindowHandle();
}
public Set<String> allwind(){
	return driver.getWindowHandles();
}
public Alert switchtoalert() {
	return driver.switchTo().alert();
}
public void switchtowindow(String address) {
	driver.switchTo().window(address);
}
public  void switchtoframe(int index) {
driver.switchTo().frame(index);
}
public void switchtoframe(String nameorid) {
	driver.switchTo().frame(nameorid);
}
public void switchtoframe(WebElement ref) {
	driver.switchTo().frame(ref);
}
}