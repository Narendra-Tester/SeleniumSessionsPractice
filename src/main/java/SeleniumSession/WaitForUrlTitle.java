package SeleniumSession;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForUrlTitle {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://classic.crmpro.com/");
		
		//Normal 
		/*WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.titleContains("customer relationship management"));
		String title = driver.getTitle();
		System.out.println(title);*/
		
		//Script using utils
		String title = waitForTitleContains("customer relationship management", 5);
		System.out.println(title);
		
		//for exception
		String title1= waitForTitleContains("customer relationship management123", 5);
		
		//For url using partial and using utils
		driver.findElement(By.linkText("Pricing")).click();
		String url = waitForUrlContains("waitForUrlContains", 5);
		System.out.println(url);
	} 
	
	public static String waitForTitleContains(String titleValue , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		
		try{
			wait.until(ExpectedConditions.titleContains(titleValue));
			return driver.getTitle();
		}catch(TimeoutException e) {
			System.out.println(titleValue + "is not found");
			e.printStackTrace();
			return null;
		}
	}
	
	//We need to provide full title
	public static String waitForTitleIs(String titleValue , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		
		try{
			wait.until(ExpectedConditions.titleIs(titleValue));
			return driver.getTitle();
		}catch(TimeoutException e) {
			System.out.println(titleValue + "is not found");
			e.printStackTrace();
			return null;
		}
	}
	
	//For partial url
	public static String waitForUrlContains(String UrlValue , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		try{
			wait.until(ExpectedConditions.urlContains(UrlValue));
			
		}catch(TimeoutException e) {
			System.out.println(UrlValue + "is not found");
			e.printStackTrace();
		}
		return driver.getCurrentUrl();
	}
	
	//For full url 
	public static String waitForUrlToBe(String UrlValue , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		try{
			wait.until(ExpectedConditions.urlToBe(UrlValue));
			
		}catch(TimeoutException e) {
			System.out.println(UrlValue + "is not found");
			e.printStackTrace();
		}
		return driver.getCurrentUrl();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
