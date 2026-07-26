package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DrpDownWithoutUsingSelect {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://orangehrm.com/en/contact-sales");
		
		List<WebElement> optionsList = driver.findElements(By.cssSelector("select#Form_getForm_Country > option"));
		
		System.out.println("No of Options :" +optionsList.size());
		
		for(WebElement e : optionsList) {
			String text = e.getText();
			if(text.trim().equals("India")) {
				e.click();
				break;
			}
		}
		

	}

}
