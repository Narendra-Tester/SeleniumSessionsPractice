package SeleniumSession;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitConcept {
	
	   static WebDriver driver;

	public static void main(String[] args) {
		
		//2.2 Explicit wait : for a specific condition with specific element
        //2.2.1 Webdriver wait
        //2.2.2 Fluent wait
		
		
		//Wait(I) : until(); <--implements-- fluentWait(C):until(){} + individual methods <--extends-- WebDriverWait(C) : no method
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By username = By.id("input-email");
		By password = By.id("input-password");
		By loginbtn = By.xpath("//input[@type='submit']");
		By logo = By.xpath("//img[@alt='naveenopencart']");
		
		//Script normal workflow
		/*WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement usernameEle = wait.until(ExpectedConditions.presenceOfElementLocated(username));
		usernameEle.sendKeys("Test@gmail.com");
		
		WebElement passwordEle = driver.findElement(password);		
		passwordEle.sendKeys("Test@123");
		
		WebElement loginbtnEle = driver.findElement(loginbtn);
		loginbtnEle.click();
		
		WebElement logoEle = wait.until(ExpectedConditions.presenceOfElementLocated(logo));
		System.out.println(logoEle.isDisplayed());*/
		
		//Script using utils -(presence of element located)
		/*waitForElementPresence(username,10).sendKeys("Test@gmail.com");
		
		getElement(password).sendKeys("Test@123");
		
		waitForElementPresence(loginbtn, 5).click();
		
		System.out.println(waitForElementPresence(logo, 5).isDisplayed());*/
		
		//script using normal(visibility of element located)
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement usernameEle = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
		usernameEle.sendKeys("Test@gmail.com");
		

	}
	
	//Util Method for Explicit Wait
	public static WebElement waitForElementPresence(By locator, long timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		
	}
	
	public static WebElement visibilityOfElementLocated(By locator, long timeout) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	

}
