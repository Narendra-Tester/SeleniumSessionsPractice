package SeleniumSession;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
public class SessionIdConcept {
	
	public static void main(String[] args) {
		
		//Quit Vs Close wrt to SessionId (SID)
		//Quit is closing all the browsers
		//Close is only close the current bowser
		//After Quit and try to perform action - Session Id null
		//After Close and try to perform action - Session Id Invalid 
		
		
		WebDriver driver = new ChromeDriver();
		//Session ID = 123
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		//Session ID = 123
	    String title =driver.getTitle();//get the title
	    //Session ID = 123
	    System.out.println("Title : " + title);
	    
	    String url = driver.getCurrentUrl();//get the current url
	    //Session ID = 123
	    System.out.println("URL of the page is : "+ url);
	    
	    // driver.quit();//Close the browser
	    driver.close();//in both the case quit and close is same
	    //Session ID = 123
	    
	    //After quit operation the session is end and if we try to perform a action even after the quit it throws -
	    //No such session Id / Session ID is null
	    
	    
	    driver = new ChromeDriver();
	    //Session ID = 456
	    driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	    //Session ID = 456 
	    System.out.println(driver.getTitle());
	    driver.quit();
	    //Session ID = 456 
	    
		
		
		
		
		
		
		
		
		
		
		
	}

}
