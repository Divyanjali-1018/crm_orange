package AutomatingTestCases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class usersAndFooterLinks {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Login
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String parent = driver.getWindowHandle();
		
		//go to admin -> enter username -> search
		driver.findElement(By.xpath("//span[contains(@class,'menu-item--name') and .='Admin']")).click();
		
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Username']//ancestor::div[contains(@class"
				+ ",'grid-item--gutters')]//input")).sendKeys("Ad","min");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		int num = new Random().nextInt(2000);
		  
		//check if records are displayed
		WebElement records=driver.findElement(By.xpath("//div[contains(@class,'orangehrm-vertical-padding')]"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(records));
		
		//take screenshot
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File target=new File("./Screenshot/admin_search"+num+".png");
		FileHandler.copy(source, target);
		
		//scroll down
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,500);");
		
		//scroll up
		js.executeScript("window.scrollBy(0,-500);");
		
		//scroll to footer
		WebElement footer=driver.findElement(By.xpath("//div[@class='oxd-layout-footer']"));
		js.executeScript("arguments[0].scrollIntoView(true);", footer);
		
		//click on the link
		WebElement footerlink=driver.findElement(By.xpath("//a[.='OrangeHRM, Inc']"));
		js.executeScript("arguments[0].click();", footerlink);
		
		//switch to new window and take screenshot
		Set<String> windows = driver.getWindowHandles();
		for(String window:windows) {
			if(!window.equals(parent)) {
				driver.switchTo().window(window);
				
				//allow all cookies
				driver.findElement(By.xpath("//button[contains(@id,'OptinAllowAll')]")).click();
				
				//take screenshot
				File src=ts.getScreenshotAs(OutputType.FILE);
				File tar=new File("./Screenshot/window"+num+".png");
				FileHandler.copy(src, tar);
				
				//close the new window
				driver.close();
			}
		}
		
		//switch back to parent
		driver.switchTo().window(parent);
		
	//close browser	
	driver.quit();

	}

}
