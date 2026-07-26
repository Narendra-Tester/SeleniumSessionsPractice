package SeleniumSession;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserWindowHandle {

	public static void main(String[] args) throws InterruptedException {
		
        WebDriver driver = new ChromeDriver();
		
		driver.get("https://orangehrm.com/contact-sales");//parent window
		Thread.sleep(3000);

		//link : <a target="_blank" --> it will open a new tab
		
		driver.findElement(By.cssSelector(".CybotCookiebotBannerCloseButton")).click();
		
		Actions act = new Actions(driver);
		act.click(driver.findElement(By.linkText("Contact Us"))).perform();//child window
		
		//Get window ids (Handles) -
		Set <String> handle = driver.getWindowHandles();
		Iterator <String> it = handle.iterator();
		
		String parentWindowID = it.next();
		System.out.println("parent window id :" +parentWindowID);
		
		String childWindowID = it.next();
		System.out.println("child window id :" +childWindowID);
		
		//Part -2 - switching work
		driver.switchTo().window(childWindowID);
		String childWindowTitle = driver.getTitle();
		System.out.println("Child window title :" +childWindowTitle);
		
		//Part -3 - Close the child window
		driver.close();
		
		//Part -4 - driver is lost: driver has to come to parent window
		driver.switchTo().window(parentWindowID);
		String parentWindowTitle = driver.getTitle();
		System.out.println("Parent window title : " +parentWindowTitle);
		
		//Close the parent window
		driver.quit();
		
		
		
		
		
	}

}
