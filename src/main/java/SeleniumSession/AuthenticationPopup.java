package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticationPopup {

    static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
 
	driver = new ChromeDriver();
	
	
	//Autehntication popup / basic auth popup - username / password	
	//driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
	//For username and password we can directly pass the username and password in the url mentioned above after //
	
	//Or method -
	String username = "admin";
	String password = "admin";
	
	driver.get("https://"+username+":"+password+"@"+"the-internet.herokuapp.com/basic_auth");
	
	
	
	
	
	
	
	

	}

}
