package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetElementException {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//Create the webelement(FE) + perform action
		//driver.findElement(By.id("input-firstname11")).sendKeys("Narendra");
		
		//NoSuchElementException-
		try {
			driver.findElement(By.id("input-firstname11")).sendKeys("Narendra");
		}
		catch(NoSuchElementException e) {
			System.out.println("Element is not found using this locator");
			e.printStackTrace();
		}
		driver.quit();
	}

}
