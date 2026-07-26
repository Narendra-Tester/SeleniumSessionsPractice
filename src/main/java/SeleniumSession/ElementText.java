package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementText {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//String header = driver.findElement(By.tagName("h1")).getText();
		//System.out.println(header);
		By headerEle = By.tagName("h1");
		
		ElementUtil eleutil = new ElementUtil(driver);
		String header = eleutil.doElementGetText(headerEle);
		System.out.println(header);
		
		

		

	}

}
