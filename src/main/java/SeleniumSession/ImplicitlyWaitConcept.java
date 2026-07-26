package SeleniumSession;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWaitConcept {

	public static void main(String[] args) {
		
		//Implicitly wait : Global wait : By default it will be applied to all web elements 
		//wont be appalied for specific web element
		//It only work for the webelement
		//wont work with non webelement : title, url, alert popup
		
		WebDriver driver = new ChromeDriver();
		//Login page : 10 sec
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement logo = driver.findElement(By.xpath("//img[@alt='naveenopencart']"));
		WebElement username = driver.findElement(By.cssSelector("#input-email"));
		
		//e3,e4,e5
		
		//Home page: 20 sec
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Login page : 10 sec
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Register page: 5
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		//Forget pass page : 0 sec : nullification of implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		
		//Unwantedly we apply the wait to every element which is not a good practice
		//Thats the reason we did not recommend the implicit wait	
		
		
		
	}

}
