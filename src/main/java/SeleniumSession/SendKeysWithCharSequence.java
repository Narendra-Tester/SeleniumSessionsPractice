package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysWithCharSequence {

    static WebDriver driver;
	
    public static void main(String[] args) throws InterruptedException {
    	
    	//Char Sequence (Interface)
    	           //String , StringBuffer , StringBuilder
	
	driver = new ChromeDriver();
	
	driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	
	driver.findElement(By.id("input-firstname"))
	              .sendKeys("Narendra","Automation","Lab");
	
	String emailPrefix = "Narendra";
	StringBuffer uniqueVlaue = new StringBuffer("_testing");
	StringBuilder uniqueNumber = new StringBuilder("_123");
	String domain = "quorum.com";
	
	driver.findElement(By.id("input-email")).sendKeys(emailPrefix + uniqueVlaue, uniqueNumber+ "@"+ domain);

	}

}
