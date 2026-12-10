package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMPage {
	WebDriver driver;
	public PIMPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[contains(@class,'oxd-topbar-body-nav-tab-item') and .='Employee List']")
	private WebElement emplist;
	
	@FindBy(xpath="//a[contains(@class,'oxd-topbar-body-nav-tab-item') and .='Add Employee']")
	private WebElement addemp;
	
	@FindBy(xpath="//a[contains(@class,'oxd-topbar-body-nav-tab-item') and .='Reports']")
	private WebElement report;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getEmplist() {
		return emplist;
	}

	public WebElement getAddemp() {
		return addemp;
	}

	public WebElement getReport() {
		return report;
	}
	
	
}
