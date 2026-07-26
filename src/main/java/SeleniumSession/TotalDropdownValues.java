package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalDropdownValues {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		//Total dropdown values in the country dropdown
		
		driver = new ChromeDriver();
		driver.get("https://orangehrm.com/en/contact-sales");
		List<WebElement> options = driver.findElements(By.xpath("//select[@name='Country']/option"));
		
		System.out.println("Total options in the dropdown are :" + options.size());
		
		for(WebElement e : options) {
			String text =  e.getText();
			System.out.println(text);
		}

	}

}
