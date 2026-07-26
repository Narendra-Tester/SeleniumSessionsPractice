package SeleniumSession;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HeadLessTesting {

	public static void main(String[] args) {
		
		//Headless - No UI/Browser
		//Speed is better
		//can perform other task on the system
		//Safari doesnot support the headless
		//Linux -OS: CICD pipelines /cloud AWS
		
		//Chrome
		ChromeOptions co = new ChromeOptions();
		//co.addArguments("--headless");
		//co.addArguments("--incognito");
		
		List<String> opsList = new ArrayList<String>();
		opsList.add("--headless");
		opsList.add("--incognito");
		co.addArguments(opsList);
		
		//Firefox
		FirefoxOptions fo = new FirefoxOptions();
		//fo.addArguments("--headless");
		//fo.addArguments("--incognito");
		
		//Edge
		EdgeOptions eo = new EdgeOptions();
		//eo.addArguments("--headless");
		//eo.addArguments("-inprivate");
		
		WebDriver driver = new ChromeDriver(co);
		//WebDriver driver = new FirefoxDriver(fo);
		//WebDriver driver = new EdgeDriver(eo);
		
		driver.get("https://google.com");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//driver.quit();
		

	}

}
