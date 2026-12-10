package com.comcast.hrm.generic.webDriverUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	WebDriver driver=null;
	public WebDriver launchbrowser(String browser) {
		
		if(browser==null) {
			return new ChromeDriver();
		}
		else if(browser.equals("chrome")) {
			return new ChromeDriver();
		}else if(browser.equals("edge")) {
			return new EdgeDriver();
		}
		else if(browser.equals("firefox")) {
			return new FirefoxDriver();
		}
		else if(browser.equals("safari")) {
			return new SafariDriver();
		}
		else {
			return new ChromeDriver();
		}
	}
	
	public void maximizeScreen(WebDriver driver) {
		driver.manage().window().maximize();
		
	}
	
	public void waitImplicitly(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	public void waitForElementPresent(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitForInvisibilityOfElement(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
}
