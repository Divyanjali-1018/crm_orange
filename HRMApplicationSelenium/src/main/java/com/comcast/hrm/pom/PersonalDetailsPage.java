package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PersonalDetailsPage {
	WebDriver driver;
	public PersonalDetailsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//h6[contains(@class,'oxd-text oxd-text--h6 orangehrm-main-title') and .='Personal Details']")
	private WebElement personaldet;
	
	@FindBy(xpath="//h6[contains(@class,'oxd-text oxd-text--h6 --strong')]")
	private WebElement user;
	
	

	public WebElement getUser() {
		return user;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getPersonaldet() {
		return personaldet;
	}
	
	public String VerifyingPersonalAndProfile() {
		if(personaldet.isDisplayed() && user.isDisplayed()) {
			return "personal details page displayed";
		}
		else {
			return "personal details page not displayed";
		}
		
	}
	
}
