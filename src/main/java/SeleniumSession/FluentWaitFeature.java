package SeleniumSession;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWaitFeature {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By username = By.id("input-email");
		
		//Fluent wait using with child class
		/*WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.
		     pollingEvery(Duration.ofSeconds(1))
                 .ignoring(NoSuchElementException.class)
                   .withMessage("-----element is not found -----");
		//If we didnot define the polling time the default polling time is 500 milisecond
		
		WebElement usernameEle = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
		usernameEle.sendKeys("Narendra@gmail.com");*/
		
		//Webdriver with fluent wait class feature: polling time, ignoring, withMessage
		
		
		
		//Wait(I):until(); <----fluentWait(c):until(){} + othermethods <--webdriver wait(c): no method + inherited methods
		//Fluent wait using parent class
		Wait <WebDriver> wait = new FluentWait<WebDriver>(driver)
				                      .withTimeout(Duration.ofSeconds(10))
		                                .pollingEvery(Duration.ofSeconds(1))
		                                   .ignoring(NoSuchElementException.class)
		                                     .withMessage("-----element is not found -----");
		
		WebElement usernameEle = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
		usernameEle.sendKeys("Narendra@gmail.com");
		
		
	}

}
