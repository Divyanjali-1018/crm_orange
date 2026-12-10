package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class addEmployeePage {
	WebDriver driver;
	public addEmployeePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="firstName")
	private WebElement firstname;
	
	@FindBy(name="middleName")
	private WebElement middlename;
	
	@FindBy(name="lastName")
	private WebElement lastname;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement save;
	public WebDriver getDriver() {
		return driver;
	}
	@FindBy(className="oxd-form-loader")
	private WebElement loader;
	
	
	public WebElement getLoader() {
		return loader;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getMiddlename() {
		return middlename;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getSave() {
		return save;
	}
	
	
	
}
