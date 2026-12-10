package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="username")
	private WebElement un;
	
	@FindBy(name="password")
	private WebElement pswd;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement loginBtn;

	public WebElement getUn() {
		return un;
	}

	public WebElement getPswd() {
		return pswd;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	public void LoginToPage(String username,String password) {
		driver.manage().window().maximize();
		un.sendKeys(username);
		pswd.sendKeys(password);
		loginBtn.click();
	}
}
