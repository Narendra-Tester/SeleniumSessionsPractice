package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class CrossBrowserTest {

	static WebDriver driver;
	
	public static void main(String[] args) {

		String browser = "safari";
		
		switch (browser.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("Please pass the right browser name .... " + browser);
			throw new BrowserException("Invalid Browser");
		}
		
		System.out.println("The browser is launching with the : " + browser);
		
        driver.get("https://naveenautomationlabs.com/");
		
		String title = driver.getTitle();//Get the title
		System.out.println("Title of the page is : "+title);
		
		//Verification point/checkpoint/Assertion : Expected vs Actual 
		if(title.equals("Welcome to Naveen AutomationLabs -")){
			System.out.println("Title is correct : Pass ");
		}
		else {
			System.out.println("Title is not correct : Fail");
		}
		
		//Automation steps + Verification(Assertion)= Automation testing
		String url = driver.getCurrentUrl();
		System.out.println("The url of the page is :"+url);
		
		if(url.contains("automationlabs.com/")) {
			System.out.println("Url is correct : Pass");
		}
		else {
			System.out.println("Url is not correct : Fail");
		}
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
