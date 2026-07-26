package SeleniumSession;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BrowserMultipleWindowHandle {

	public static void main(String[] args) throws InterruptedException {
		
        WebDriver driver = new ChromeDriver();
		
		driver.get("https://orangehrm.com/contact-sales");//parent window
		Thread.sleep(3000);
		String parentWindow = driver.getWindowHandle();
		
		driver.findElement(By.cssSelector(".CybotCookiebotBannerCloseButton")).click();
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.COMMAND).sendKeys(Keys.END).perform();//Goes to footer of the page
		
		WebElement facebookEle = driver.findElement(By.xpath("//a[contains(@href,'facebook')]"));
		//WebElement linkedInEle = driver.findElement(By.xpath("//a[contains(@href,'linkedin')]"));
		WebElement xEle = driver.findElement(By.xpath("//a[contains(@href,'x')]"));
		WebElement youtubeEle = driver.findElement(By.xpath("//a[contains(@href,'youtube')]"));
		WebElement instagramEle = driver.findElement(By.xpath("//a[contains(@href,'instagram')]"));
		
		
		facebookEle.click();
		//linkedInEle.click();
		xEle.click();
		youtubeEle.click();
		instagramEle.click();
		
		Set <String> handles = driver.getWindowHandles();
		Iterator <String> it = handles.iterator();
		
		while(it.hasNext()) {
			String windowId = it.next();
			driver.switchTo().window(windowId);
			System.out.println(driver.getCurrentUrl());
			if(!windowId.equals(parentWindow)) {
				driver.close();
			}
			
		}
		//Come back to prent window
		driver.switchTo().window(parentWindow);
		
		System.out.println("Parent window title :" +driver.getTitle());
		
	}

}
