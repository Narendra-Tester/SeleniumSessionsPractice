package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FrameHandling {

    static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
 
		driver = new ChromeDriver();
		
		driver.get("https://classic.crmpro.com/");
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("apiautomation");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Selenium@12345");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		Thread.sleep(3000);
		
		driver.switchTo().frame("mainpanel");
		
		Actions act = new Actions (driver);
		act.moveToElement(driver.findElement(By.linkText("CONTACTS"))).perform();
		Thread.sleep(3000);
		driver.findElement(By.linkText("New Contact")).click();
		Thread.sleep(4000);
		driver.findElement(By.id("first_name")).sendKeys("Narendra");
		
		

	}

}
