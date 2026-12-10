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

public class addLeaveAndEntitlement {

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
		
		//add the employee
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
		
		//display the message
		String msg=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]")).getText();
		System.out.println(msg);
		
		//Go to Leave ->configure -> Leave Types ->add
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//span[contains(@class,'main-menu-item--name') and .='Leave']")))).click();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//span[contains(@class,'body-nav-tab-item') and .='Configure ']")))).click();
		driver.findElement(By.xpath("//a[contains(@class,'oxd-topbar-body-nav-tab-link') and .='Leave Types']")).click();
		driver.findElement(By.xpath("//button[contains(@class,'oxd-button--secondary') and .=' Add ']")).click();
		
		String leave="Casual Leave QA";
		Random rand=new Random();
		int num=rand.nextInt(500);
		
		//add leave type
		driver.findElement(By.xpath("//label[contains(@class,'field-required')]//ancestor::div[@class='oxd-form-row']//input")).sendKeys(leave+num);
	//	wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.className("oxd-form-loader"))));
		driver.findElement(By.xpath("//button[contains(@type,'submit') and .=' Save ']")).click();
		
		
		//find the leave type in the list
		//div[contains(@class,'oxd-table-row--with-border')]//div[contains(@class,'oxd-padding-cell') and contains(.,'"+leave+num+"')]
		WebElement leavetypefind=driver.findElement(By.xpath("	//div[contains(@class,'oxd-table-row--with-border')]//div[contains(@class,'oxd-padding-cell') and contains(.,'"+leave+num+"')]"));
		//WebElement leavetypefind=driver.findElement(By.xpath("//div[contains(@class,'oxd-padding-cell')][2]//div[.='"+leave+num+"']"));
		wait.until(ExpectedConditions.visibilityOf(leavetypefind));
		String leavetypefindString=leavetypefind.getText();
		if(leavetypefindString.equals(leave+num)) {
			System.out.println("Leave type found");
			
		//if leave type is added, Go to entitlement -> add entitements 
		driver.findElement(By.xpath("//span[contains(@class,'oxd-topbar-body-nav-tab-item') and .='Entitlements ']")).click();
		driver.findElement(By.xpath("//a[contains(@class,'oxd-topbar-body-nav-tab-link') and .='Add Entitlements']")).click();
			
		// add entitlement	    
		Actions action=new Actions(driver);
		driver.findElement(By.xpath("//label[contains(@class,'field-required') and .='Employee Name']"
					+ "//ancestor::div[contains(@class,'grid-item--gutters')]//input")).sendKeys(firstname+" "+lastname+number);
		Thread.sleep(3000);
		action.sendKeys(Keys.ARROW_DOWN).perform();
		action.sendKeys(Keys.ENTER).perform();
			
		driver.findElement(By.xpath("//label[contains(@class,'field-required') and .='Leave Type']"
					+ "//ancestor::div[contains(@class,'grid-item--gutters')]//div[@class='oxd-select-text--after']")).click();
			
		WebElement leaveTypesList=driver.findElement(By.xpath("//div[@class='oxd-select-dropdown --positon-bottom']"));
		wait.until(ExpectedConditions.visibilityOf(leaveTypesList));
		driver.findElement(By.xpath("//div[@class='oxd-select-option']//span[.='"+leave+num+"']")).click();

		driver.findElement(By.xpath("//label[contains(@class,'field-required') and .='Entitlement']"
					+ "//ancestor::div[contains(@class,'grid-item--gutters')]//input")).sendKeys("10");
			
		//WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.className("oxd-form-loader"))));
		driver.findElement(By.xpath("//button[contains(@type,'submit') and .=' Save ']")).click();
			
		driver.findElement(By.xpath("//p[contains(@class,'text--card-title') and .='Updating Entitlement']//ancestor::div[@role='document']//button[contains(.,' Confirm ')]")).click();
			
		//display the msg
		String msg2=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]")).getText();
		System.out.println("Entitlement saving status: "+msg2);
		
			
		driver.quit();
		}
		
		else {
			System.out.println("Leave type not found");
			driver.quit();
		}
	}

}
