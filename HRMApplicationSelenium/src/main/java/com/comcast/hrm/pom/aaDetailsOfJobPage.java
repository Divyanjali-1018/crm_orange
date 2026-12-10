package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class aaDetailsOfJobPage {
	
	WebDriver driver;
	public aaDetailsOfJobPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//label[@class='oxd-label oxd-input-field-required']/ancestor::div[@class='oxd-form-row']//input")
	private WebElement jobtitleinput;
	
	@FindBy(xpath="(//label[@class='oxd-label']/ancestor::div[@class='oxd-form-row'])[1]//textarea")
	private WebElement jobdescription;
	
	@FindBy(xpath="//button[contains(@type,'submit') and .=' Save ']")
	private WebElement save;
	
	@FindBy(xpath="//p[contains(@class,'oxd-text oxd-text--p oxd-text--toast-message oxd-toast-content-text') and .='Successfully Saved']")
	private WebElement msg;
	
	public WebElement getMsg() {
		return msg;
	}

	public WebElement getSave() {
		return save;
	}

	public WebElement getJobtitleinput() {
		return jobtitleinput;
	}

	public WebElement getJobdescription() {
		return jobdescription;
	}
}
