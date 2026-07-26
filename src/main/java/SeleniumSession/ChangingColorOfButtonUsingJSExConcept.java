package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChangingColorOfButtonUsingJSExConcept {

	public static void main(String[] args) throws InterruptedException {
		
         WebDriver driver = new ChromeDriver();
		
		driver.get("https://classic.crmpro.com/");
		Thread.sleep(3000);
		
		/*WebElement loginButton = driver.findElement(By.xpath("//input[@type='submit']"));
		
		JavaScriptUtil jsUtil =  new JavaScriptUtil(driver);
		jsUtil.flash(loginButton);

		WebElement userName = driver.findElement(By.name("username"));
		jsUtil.flash(userName);
		userName.sendKeys("Narendra Automation");
				
		WebElement password = driver.findElement(By.name("password"));
		jsUtil.flash(password);
		password.sendKeys("Narendra@123");*/
		
		WebElement loginButton = driver.findElement(By.xpath("//input[@type='submit']"));
		WebElement userName = driver.findElement(By.name("username"));
		
		JavaScriptUtil jsUtil =  new JavaScriptUtil(driver);
		jsUtil.drawBorder(loginButton);
		jsUtil.drawBorder(userName);
		
		//Click --> Normal Click --> Action Class Click --> JS Click(100% click + better performance)
		//WebElement registerLink = driver.findElement(By.id("Register"));
		//jsUtil.clickElementByJS(registerLink);
		
	}

}
