package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClickSendKeys {

    static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By firstName = By.id("input-firstname");
		WebElement firstNameEle = driver.findElement((firstName));
		
		By policyCheck = By.name("agree");
		WebElement policyCheckEle = driver.findElement(policyCheck);
		
		//this method directly enter the value without clicking the field......
		//firstNameEle.sendKeys("Narendra Automation");
		
		//This method move to element(fn) --> click(fn) --> sendKeys(value)
		Actions act = new Actions(driver);
		act.sendKeys(firstNameEle, "Narendra Automation").perform();
		
		//This method move to element(policycheck) --> click(agree)
		act.click(policyCheckEle).perform();

		//VIMP question - what is difference between normal sendKeys and actionclass sendKeys......
		//Normal send keys directly enter the value in the field/target element
		//And Actions Class sendkeys firstly movetoelement click the target and then enter the value
		
		//Actions --> selenium 4.x : WebDriver w3c recommended
	}

}
