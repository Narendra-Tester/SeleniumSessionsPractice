package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalLinks {

	static WebDriver driver;
	public static void main(String[] args) {
		
		//Find Elements - Multiple Elements --> Return - list<webelements>
		//Find Element - Single Element --> webelement + click, sk , isDisplyed
		
		//Total links on the page 
		//print the text of each link on the console
		//do not include those links which have no text/blank text
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		
		int linkscount = alllinks.size();
		System.out.println(" The total number of links on the page are: " +linkscount);
		
		//Iterate the list: Using For each loop
		for(WebElement e : alllinks ) {
			String text = e.getText();	
			if(text.length() != 0) {
			System.out.println(text);
			    }
			}
		
		System.out.println("--------------------------------");
		
		//Using Index for loop
		for(int i=0; i<alllinks.size(); i++) {
			String text = alllinks.get(i).getText();
			if(text.length() != 0) {
				System.out.println(text);
				    }
		}

	}

}
