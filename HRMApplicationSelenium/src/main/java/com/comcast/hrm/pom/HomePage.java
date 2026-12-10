package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[contains(@class,'oxd-main-menu-item') and .='PIM']")
	private WebElement PIM;
	
	@FindBy(xpath="//div[contains(@class,'oxd-main-menu-search')]//input[@placeholder='Search']")
	private WebElement Search;
	
	@FindBy(xpath="//a[contains(@class,'oxd-main-menu-item') and .='Admin']")
	private WebElement Admin;
	
	@FindBy(xpath="//a[contains(@class,'oxd-main-menu-item') and .='Dashboard']")
	private WebElement Dashboard;
	
	@FindBy(xpath="//span[@class='oxd-userdropdown-tab']")
	private WebElement profile;
	
	@FindBy(xpath="//a[contains(@class,'oxd-userdropdown-link') and .='Logout']")
	private WebElement logout;
	
	public WebDriver getDriver() {
		return driver;
	}
	

	public WebElement getPIM() {
		return PIM;
	}

	public WebElement getSearch() {
		return Search;
	}

	public WebElement getAdmin() {
		return Admin;
	}

	public WebElement getDashboard() {
		return Dashboard;
	}
	
	public void Logout() {
		profile.click();
		logout.click();
	}
	
}
