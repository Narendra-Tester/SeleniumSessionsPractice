package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsTabSequence {

static WebDriver driver;
	
	    public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement firstNameEle = driver.findElement(By.id("input-firstname"));
		
		Actions act = new Actions(driver);
		act.sendKeys(firstNameEle, "Narendra")
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys("Mathur")
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys("Mathur1254@gmail.com")
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys("85968569854")
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys("Narendra@123")
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys("Narendra@123")
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys(Keys.SPACE)
		   .sendKeys(Keys.TAB)
		   .pause(200)
		   .sendKeys(Keys.ENTER)	
		     .build()
		       .perform();
		   
		   
		   
	}

}
