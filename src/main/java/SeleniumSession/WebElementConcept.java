package SeleniumSession;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement; 

public class WebElementConcept {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		//<h2> --> header
		//<p> --> paragraph
		//<input --> textbox
		//<a --> links
		
        driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		//Find the element and perform action(click, sendkeys, getText, isDisplayed,.....)
		
		//1. 
		//driver.findElement(By.id("input-email")).sendKeys("narendrapolawar2328@gmail.com");
		//driver.findElement(By.id("input-password")).sendKeys("Narendra@123");
		
		//2.Reusable of the element and not create everytime 
		//WebElement emailIdEle = driver.findElement(By.id("input-email"));
		//WebElement passwordEle = driver.findElement(By.id("input-password"));
		
		//emailIdEle.sendKeys("narendrapolawar2328@gmail.com");
		//passwordEle.sendKeys("Narendra@123");
		
		//3.Using By Locator
		//By emailId = By.id("input-email");
		//By password = By.id("input-password");
		
		//WebElement emailIdEle = driver.findElement(emailId);
		//WebElement passwordEle = driver.findElement(password);
		
		//emailIdEle.sendKeys("narendrapolawar2328@gmail.com");
		//passwordEle.sendKeys("Narendra@123");
		
		//4. Using BY locator + util function
		/*By emailId = By.id("input-email");
		By password = By.id("input-password");
		
		WebElement emailIdEle = getElement(emailId);
		WebElement passwordEle = getElement(emailId);
		
		emailIdEle.sendKeys("narendrapolawar2328@gmail.com");
		passwordEle.sendKeys("Nerendra@123");*/
		
		//5. using By locator + util funtion : getelement and sendkeys 
		/*By emailId= By.id("input-email");
		By password = By.id("input-password");
		
		doSendKeys(emailId,"narendrapolawar2328@gmail.com");
		doSendKeys(password,"Narendra@123");*/
		
		//6. using by locator + element util class : get element , send keys
		By emailId= By.id("input-email");
		By password = By.id("input-password");
		
		ElementUtil eleutil = new ElementUtil(driver);
		eleutil.doSendKeys(emailId, "narendrapolawar2328@gmail.com");
		eleutil.doSendKeys(password, "Narendra@10");
	
	}
	public static void doSendKeys(By locator,String value) {
		//FE + action 
		getElement(locator).sendKeys(value);}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
   }
	
	
	
	
	

}
