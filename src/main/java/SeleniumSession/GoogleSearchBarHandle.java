package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchBarHandle {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
		
		driver.findElement(By.xpath("//textarea[@jsname='yZiJbe']")).sendKeys("naveen automation lab");
		
	    Thread.sleep(3000);
	    
	    List<WebElement> searchItems = driver.findElements(By.xpath("//div[@class='wM6W7d']/span"));
	    
	    System.out.println(" Total Search Items :" +searchItems.size());
	    
	    for(WebElement e : searchItems ) {
	    	String text = e.getText();
	    	if(text.length() != 0) {
	    	System.out.println("Suggestion :" + text);
	    	if(text.contains("playwright course")) {
	    		e.click();
	    		break;
	    	}
	    	}
	    }
	    
		
		

	}

}
