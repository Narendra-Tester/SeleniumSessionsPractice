package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeConcept {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		 
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		/*String Attributevalue = driver.findElement(By.id("input-firstname")).getAttribute("placeholder");
		String namevalue = driver.findElement(By.id("input-firstname")).getAttribute("name");
		String narendravalue = driver.findElement(By.id("input-firstname")).getAttribute("narendra");

		System.out.println(Attributevalue);
		System.out.println(namevalue);
		System.out.println(narendravalue);*/
		
		//Interview Questions - If user enter a value in first name and we have to fetch the entered value and print it on console
		
		/*driver.findElement(By.id("input-firstname")).sendKeys("Narendra Automation");
		String enteredname = driver.findElement(By.id("input-firstname")).getAttribute("value");
		System.out.println(enteredname);*/
		
		By firstName = By.id("input-firstname");
		
		ElementUtil eleutil = new ElementUtil(driver);
		eleutil.doSendKeys(firstName, "Narendra Automation");
		String placeholdervalue = eleutil.getElementAttribute(firstName, "placeholder");
		String enteredvalue = eleutil.getElementAttribute(firstName, "value");
		
		System.out.println(placeholdervalue);
		System.out.println(enteredvalue);
		
		
	}

}
