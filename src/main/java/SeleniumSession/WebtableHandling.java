package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebtableHandling {

	static WebDriver driver;
	public static void main(String[] args) {
		
			 driver = new ChromeDriver();
			
			driver.get("https://naveenautomationlabs.com/opencart/ui/webtable.html");
			
			//driver.findElement(By.xpath("//td[text()='Joe.Root']/preceding-sibling::td/input[@type='checkbox']")).click();

			//driver.findElement(By.xpath("//td[text()='John.Smith']/preceding-sibling::td/input[@type='checkbox']")).click();
			
			selectUsername("Joe.Root");
			selectUsername("John.Smith");
			selectUsername("Jasmine.Morgan");
			selectUsername("Jordan.Mathews");
			selectUsername("Kevin.Mathews");	
			
	}
	//There are 2 types of util class
	//1."Generic util" - which is used for the any page or any application 
	//2."Application based util" - which is used for specific application or specific page
	public static void selectUsername(String username) {
		driver.findElement(By.xpath("//td[text()='"+username+"']/preceding-sibling::td/input[@type='checkbox']")).click();	
	}

}
