package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {
	WebDriver driver;
	public AdminPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[contains(@class,'oxd-topbar-body-nav-tab-item') and .='Job ']")
	private WebElement job;
	
	@FindBy(xpath="//a[contains(@class,'oxd-topbar-body-nav-tab-link') and .='Job Titles']")
	private WebElement jobtitles;
	
	
	public WebElement getJob() {
		return job;
	}

	public WebElement getJobtitles() {
		return jobtitles;
	}
	
	
	
}
