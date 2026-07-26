package SeleniumSession;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StaleElementReferenceException {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		//Dom v1
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		/*WebElement username = driver.findElement(By.id("input-email"));//Dom v1
		
		username.sendKeys("Narendra@gmail.com");//Dom v1
		
		Thread.sleep(3000);
		
		driver.navigate().refresh();//refresh th page --- Dom is also refreshed
		//Dom v2
		username = driver.findElement(By.id("input-email"));//Dom v2
		
		Thread.sleep(3000);
		
		username.sendKeys("Neesha@gmail.com");*/
		
		
		
		//To overcome the issue of page refresh we use by locator and getElement approach
		 
		By username = By.id("input-email11");
		
		/*getElement(username).sendKeys("narendra@gmail.com");
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		Thread.sleep(3000);
		
		getElement(username).sendKeys("narendra1234@gmail.com");*/
		
		
		
		
		//getElement with wait 
		
		getElement(username, 10).sendKeys("Narendra@gmail.com");
		
		

	}
	//getElement without wait
	public static WebElement  getElement(By locator) {
		return driver.findElement(locator);
	}
	
	//getElement with wait
	public static WebElement  getElement(By locator ,long timeOut) {
		try {
			return driver.findElement(locator);
		}
		catch(NoSuchElementException e) {
			System.out.println("Element is not find using : " +locator);
			e.printStackTrace();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		}
	}
	
	

}
