package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BigBasketMoveToElement {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		
		//By shopByCatagory = By.xpath("//button[contains(@id,'headlessui-menu-button-:Ramkj6:')]");

		By shopByCatagory = By.id("headlessui-menu-button-:Ramkj6:");
		By foodCourt = By.linkText("Food Court");
		By coldBeverages = By.linkText("Cold Beverages");
		By icedTea = By.linkText("Iced Tea");
		
		/*Actions act = new Actions(driver);

		driver.findElement(shopByCatagory).click();
		Thread.sleep(2000);
		act.moveToElement(driver.findElement(foodCourt)).perform();
		Thread.sleep(2000);
		act.moveToElement(driver.findElement(coldBeverages)).perform();
		Thread.sleep(2000);
		driver.findElement(icedTea).click();*/
		
		handleMenuItemLevel4(shopByCatagory, foodCourt, coldBeverages, icedTea);
		
		
	}

	public static void handleMenuItemLevel4(By menu1, By menu2, By menu3, By menu4) throws InterruptedException {
		
		Actions act = new Actions(driver);
		driver.findElement(menu1).click();
		Thread.sleep(2000);
		act.moveToElement(driver.findElement(menu2)).perform();
		Thread.sleep(2000);
		act.moveToElement(driver.findElement(menu3)).perform();
		Thread.sleep(2000);
		driver.findElement(menu4).click();
		
		
	}
}
