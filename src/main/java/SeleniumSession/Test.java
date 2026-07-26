package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Test {

	static WebDriver driver;
	
	public static void main(String[] args) {
	 System.out.println("Testing");
	 
	 //driver = new ChromeDriver();
	 driver = new FirefoxDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	

	}

}
