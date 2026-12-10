package AutomatingTestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class addJobTitleAndDelete {

	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Login
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		String JobTitle="QA";
		
		
		//navigate to admin->job->job titles
		driver.findElement(By.xpath("//span[contains(@class,'oxd-main-menu-item--name') and .='Admin']")).click();
		driver.findElement(By.xpath("//span[contains(@class,'nav-tab-item') and .='Job ']")).click();
		driver.findElement(By.xpath("//a[contains(@class,'nav-tab-link') and .='Job Titles']")).click();
		driver.findElement(By.xpath("//button[contains(@type,'button') and .=' Add ']")).click();
		
		
		//-> add a job title
		driver.findElement(By.xpath("//label[contains(@class,'input-field-required') and .='Job Title']/"
				+ "ancestor::div[@class='oxd-form-row']//input")).sendKeys(JobTitle);
		
		//add a job description
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Job Description']/"
				+ "ancestor::div[@class='oxd-form-row']//textarea")).sendKeys("Added by Divya");
		driver.findElement(By.xpath("//button[contains(@type,'submit') and .=' Save ']")).click();
		
		//display the msg
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	//	String msg=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[contains(@class,'oxd-text--toast-message')]"))).getText();
		String msg=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]")).getText();
		System.out.println(msg);
		
		//find the job title and delete it 
		driver.findElement(By.xpath("//div[contains(@class,'oxd-padding-cell') and .='"+JobTitle+"']/ancestor::div[contains(@class,'row--with-border')]"
				+ "/descendant::button//i[contains(@class,'bi-trash')]")).click();
		WebElement delete=driver.findElement(By.xpath("//p[contains(@class,'text--card-title')]//ancestor::div[@role='document']//descendant::button[.=' Yes, Delete ']"));
		wait.until(ExpectedConditions.visibilityOf(delete));
		delete.click();
		
		//display the msg
		String result=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]")).getText();
		System.out.print(result);
		
		//close the browser
		driver.quit();
	}

}
