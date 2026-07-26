package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementClick {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//Lonks, buttons, checkboxes, radiobuttons
		//driver.findElement(By.name("agree")).click();
		//driver.findElement(By.linkText("Forgotten Password")).click();
		
		By agreeCheckBox = By.name("agree");
		By forgetPasswordLink = By.linkText("Forgotten Password");
		
		doClick(agreeCheckBox);
		doClick(forgetPasswordLink);

	}
	
	public static void doClick(By locator) {
		getElement(locator).click();
	}
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
