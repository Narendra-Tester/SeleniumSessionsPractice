package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageTest {

	public static void main(String[] args) throws InterruptedException {
		
		BrowserUtils brutil = new BrowserUtils();
		
		WebDriver driver = brutil.initDriver("chrome");
		
		brutil.enterUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By emailId= By.id("input-email");
		By password = By.id("input-password");
		
		ElementUtil eleutil = new ElementUtil(driver);
		eleutil.doSendKeys(password, "Narendra@123");
		eleutil.doSendKeys(emailId, "narendrapolawar2328@gmail.com");
		
		Thread.sleep(5000);
		
		brutil.quitBrowser();
	}

}
