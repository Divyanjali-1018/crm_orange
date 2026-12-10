package AutomatingTestCases;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class addPersonalDetailsAndDownloadRecords {

	public static void main(String[] args) throws InterruptedException {
		
		HashMap<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.defaultDirectory()", "C:\\crm data");
		prefs.put("download.prompt_for_download", false);
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver=new ChromeDriver(options);
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Login
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//checking if dashboard is displayed
		String head=driver.findElement(By.xpath("//h6[contains(@class,'breadcrumb-module')]")).getText();
		System.out.println(head+"-- is displayed");
		
		//Go to PIM ->add employee 
		driver.findElement(By.xpath("//span[contains(@class,'menu-item--name') and .='PIM']")).click();
		driver.findElement(By.xpath("//a[contains(@class,'nav-tab-item') and .='Add Employee']")).click();
		
		//click save without entering any details
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.className("oxd-form-loader"))));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//capture the errors and color and print
		List<WebElement> errors = driver.findElements(By.xpath("//span[contains(@class,'oxd-input-field-error-message')]"));
		for(WebElement error:errors) {
			String msg=error.getText();
			System.out.println(msg+" fields are empty");
			System.out.println(error.getCssValue("color"));		
		}
		
		//add profile picture
		WebElement upload = driver.findElement(By.xpath("//input[@type='file']"));
		upload.sendKeys("C:\\Users\\Mahesh\\OneDrive\\Pictures\\Saved Pictures\\Picture1.png");
		System.out.println("Profile picture successfully uploaded");
		
		//enter details
		String firstname = "Vijay";
		String lastname = "Tester";
		int number = new Random().nextInt(2000);
		
		
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys(firstname);
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lastname+number);
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Employee Id']//ancestor::div[@class='oxd-grid-item oxd-grid-item--gutters']//input")).clear();
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Employee Id']//ancestor::div[@class='oxd-grid-item oxd-grid-item--gutters']//input")).sendKeys("600");
		
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.className("oxd-form-loader"))));
		driver.findElement(By.xpath("//button[contains(@type,'submit') and .=' Save ']")).click();
		
		//display the message
		String msg=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]")).getText();
		System.out.println(msg);
		
		
		//check if personal details page is displayed
		String text=driver.findElement(By.xpath("//h6[contains(.,'Personal Details')]")).getText();
		System.out.println(text+" Page Dispalyed");
		
		//enter Other ID
	//	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.className("oxd-form-loader"))));
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Other Id']//ancestor::div[contains(@class,'input-field-bottom-space')]//input")).sendKeys("00"+number);
		
		//nationality
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Nationality']"
				+ "//ancestor::div[contains(@class,'input-field-bottom-space')]//div[@class='oxd-select-text--after']")).click();
		driver.findElement(By.xpath("//div[@role='listbox']//div//span[.='Indian']")).click();
		
		//marital status
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Marital Status']"
				+ "//ancestor::div[@class='oxd-input-group oxd-input-field-bottom-space']//div[@class='oxd-select-text--after']")).click();
		driver.findElement(By.xpath("//div[@role='listbox']//div//span[.='Single']")).click();
		
		//date of birth
		driver.findElement(By.xpath("//label[contains(@class,'oxd-label') and .='Date of Birth']"
				+ "//ancestor::div[@class='oxd-input-group oxd-input-field-bottom-space']//input")).click();
		driver.findElement(By.xpath("//div[contains(@class,'month-selected')]//i[contains(@class,'button__icon')]")).click();
		driver.findElement(By.xpath("//ul[@class='oxd-calendar-dropdown']//li[.='July']")).click();
		driver.findElement(By.xpath("//div[contains(@class,'selector-year')]//i[contains(@class,'button__icon')]")).click();
		driver.findElement(By.xpath("//ul[@class='oxd-calendar-dropdown']//li[.='2003']")).click();
		driver.findElement(By.xpath("//div[contains(@class,'dates-grid')]//descendant::div[@class='oxd-calendar-date-wrapper' and .='18']")).click();
		
		//gender
		driver.findElement(By.xpath("//div[@class='oxd-radio-wrapper']//label[.='Male']")).click();
		
		//submit
		driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
		
		String msg2=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]")).getText();
		System.out.println(msg2);
		
		//Go to maintainence
		driver.findElement(By.xpath("//span[contains(@class,'menu-item--name') and .='Maintenance']")).click();
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//go to access records
		driver.findElement(By.xpath("//a[.='Access Records']")).click();
		driver.findElement(By.xpath("//input[contains(@placeholder,'hints...')]")).sendKeys(firstname+"  "+lastname+number);
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.sendKeys(Keys.ARROW_DOWN).perform();
		action.sendKeys(Keys.ENTER).perform();
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		WebElement selected=driver.findElement(By.xpath("//h6[.='Selected Employee']"));
		
		if(selected.isDisplayed()) {
			System.out.println("selected employees displayed");
		}
		
		//download records 
		driver.findElement(By.xpath("//button[.=' Download ']")).click();
		System.out.println("Records downloaded successfully");
		driver.quit();
		
	}
}
