package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsScrolling {

	static WebDriver driver;
	
    public static void main(String[] args) throws InterruptedException {
	
	driver = new ChromeDriver();
	
	driver.get("https://www.amazon.in/");
	
	Actions act = new Actions(driver);
	
	//Partial Scrolling -(Slowly slowly)
	act.sendKeys(Keys.PAGE_DOWN).perform();
	Thread.sleep(5000);
	act.sendKeys(Keys.PAGE_UP).perform();
	 
	//Go to footer of the page
	//Window: ctrl + Arrow Down/Up
	/*act.sendKeys(Keys.CONTROL).sendKeys(Keys.END).perform();
	Thread.sleep(3000);
	act.sendKeys(Keys.CONTROL).sendKeys(Keys.HOME).perform();
	Thread.sleep(3000);
	act.sendKeys(Keys.CONTROL).sendKeys(Keys.END).perform();
	Thread.sleep(3000);
	act.sendKeys(Keys.CONTROL).sendKeys(Keys.HOME).perform();
	Thread.sleep(3000);
	act.sendKeys(Keys.CONTROL).sendKeys(Keys.END).perform();
	Thread.sleep(3000);
	act.sendKeys(Keys.CONTROL).sendKeys(Keys.HOME).perform();
	Thread.sleep(3000);*/
	
	//Scroll to element : scrollIntoView : 4x
	act.scrollToElement(driver.findElement(By.linkText("Careers")))
	    .pause(2000)
	       .click(driver.findElement(By.linkText("Help")))
	          .perform();
	
	//Lets try with another application
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	
	act.scrollToElement(driver.findElement(By.linkText("About Us")))
	     .pause(2000)
	        .click(driver.findElement(By.linkText("Delivery Information")))
	          .perform();
	    		   
	
	
	
	
	
	
	
	
	
	
	
	
	}

}
