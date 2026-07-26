package SeleniumSession;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver; 
public class WebDriverBasics {

	public static void main(String[] args) {
		
		//ChromeDriver driver  = new ChromeDriver();
		
		//Automation steps 
		//WebDriver driver = new ChromeDriver();//Launch chrome browser
		//WebDriver driver = new FirefoxDriver();//Launch firefox browser
		WebDriver driver = new EdgeDriver();//Launch edge browser
		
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
		driver.quit();//Close the browser
		
		
		
		
		
		
		
		
	}

}
