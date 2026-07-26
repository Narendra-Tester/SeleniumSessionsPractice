package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElement {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://www.spicejet.com/");
		
		/*WebElement addOns = driver.findElement(By.xpath("//div[text()='Add-ons']"));
		
		Actions act = new Actions(driver);
		
		//act.moveToElement(addOns).perform();
		act.moveToElement(addOns).build().perform();
		
		driver.findElement(By.xpath("//div[text()='SpiceCafé']")).click();*/
		
		//TC 1 - 
		/*By addOns = By.xpath("//div[text()='Add-ons']");
		
		By spiceCafe =By.xpath("//div[text()='SpiceCafé']");
		
		handleMenu(addOns, spiceCafe);*/
		
		//TC 2 -
        By spiceClub = By.xpath("//div[text()='SpiceClub']");
		
		By creditCards =By.xpath("//div[text()='Credit Cards']");
		
		handleMenu(spiceClub, creditCards);
	}
	
	public static void handleMenu(By parentLocator, By childLocator) {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(parentLocator)).perform();
		getElement(childLocator).click();
		
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
