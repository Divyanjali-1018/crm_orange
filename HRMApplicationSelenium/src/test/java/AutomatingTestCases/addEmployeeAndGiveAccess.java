package AutomatingTestCases;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class addEmployeeAndGiveAccess {
	

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Login
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//Go to PIM -> add employee
		driver.findElement(By.xpath("//span[contains(@class,'menu-item--name') and .='PIM']")).click();
		driver.findElement(By.xpath("//a[contains(@class,'nav-tab-item') and .='Add Employee']")).click();
		
		String firstname = "Pooja";
		String lastname = "Tester";
		int number = new Random().nextInt(2000);
		
		//add the new employee
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys(firstname);
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lastname+number);
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Employee Id']//ancestor::div[contains(@class,'grid-item--gutters')]//input")).clear();
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Employee Id']//ancestor::div[contains(@class,'grid-item--gutters')]//input")).sendKeys("600");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement formloader = driver.findElement(By.className("oxd-form-loader"));
		if(formloader.isDisplayed()) {
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.className("oxd-form-loader"))));
		driver.findElement(By.xpath("//button[contains(@type,'submit') and .=' Save ']")).click();
		}
		else {
			driver.findElement(By.xpath("//button[contains(@type,'submit') and .=' Save ']")).click();
		}
		
		//display the msg
		WebElement toast=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]"));
		wait.until(ExpectedConditions.visibilityOf(toast));
		String msg=toast.getText();
		System.out.println(msg);
		
		
		//Go to Admin ->user management -> users -> add
		driver.findElement(By.xpath("//span[contains(@class,'oxd-main-menu-item') and .='Admin']")).click();
		
//		driver.findElement(By.xpath("//span[contains(@class,'nav-tab-item') and .='User Management ']")).click();
//		driver.findElement(By.xpath("//a[contains(@class,'body-nav-tab-link') and .='Users']")).click();
		driver.findElement(By.xpath("//button[contains(@type,'button') and .=' Add ']")).click();
		
		//select user role
		driver.findElement(By.xpath("//div[contains(@class,'oxd-grid-item--gutters') and contains(.,'User Role')]/descendant::div[contains(@class,'oxd-select-text--active')]")).click();
		
		WebElement userrole=driver.findElement(By.xpath("//div[contains(@class,'select-dropdown')]//div//span[.='ESS']"));
		wait.until(ExpectedConditions.visibilityOf(userrole));
		userrole.click();
		
		
		//enter employee name
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys(firstname+" "+lastname+number);
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.sendKeys(Keys.ARROW_DOWN).perform();
		action.sendKeys(Keys.ENTER).perform();
		
		//enter status
		driver.findElement(By.xpath("//div[contains(@class,'oxd-grid-item--gutters') and contains(.,'Status')]/descendant::div[contains(@class,'oxd-select-text--active')]")).click();
		WebElement status=driver.findElement(By.xpath("//div[contains(@class,'select-dropdown')]//div//span[.='Enabled']"));
		wait.until(ExpectedConditions.visibilityOf(status));
		status.click();
		
		//enter username
		driver.findElement(By.xpath("//label[contains(@class,'input-field-required') and .='Username']//ancestor::div[contains(@class,'input-field')]//input")).sendKeys(firstname+" "+lastname+number);
		
		//enter password
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Password']//ancestor::div[contains(@class,'input-field-bottom-space')]//input")).sendKeys(firstname+"123");
		
		//confirm password
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Confirm Password']//ancestor::div[contains(@class,'input-field')]//input")).sendKeys(firstname+"123");
		
		//save
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		String msg2=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]")).getText();
		System.out.println(msg2);
		
		//profile
		driver.findElement(By.xpath("//li[@class='oxd-userdropdown']")).click();
		
		//logout
		driver.findElement(By.xpath("//a[contains(@class,'oxd-userdropdown-link') and .='Logout']")).click();	
		
		//login
		driver.findElement(By.name("username")).sendKeys(firstname+" "+lastname+number);
		driver.findElement(By.name("password")).sendKeys(firstname+"123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//verify whether logged in or not
		String result=	driver.findElement(By.xpath("//h6[contains(@class,'topbar-header-breadcrumb')]")).getText();
		if(result.equals("Dashboard")) {
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}
		
		//close the browser
		driver.quit();
	
		}

}
