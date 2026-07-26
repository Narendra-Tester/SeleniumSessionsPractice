package SeleniumSession;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExcutorConcept {

	public static void main(String[] args) throws InterruptedException {
		
        WebDriver driver = new ChromeDriver();
		
		//driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.get("https://classic.crmpro.com/");
		Thread.sleep(3000);

		//JavaScriptExecutor --- interface : ExecuteScript();
		
		/*JavascriptExecutor js = (JavascriptExecutor)driver;
		String title = js.executeScript("return document.title").toString();
		System.out.println(title);
		
		String url = js.executeScript("return document.URL").toString();
		System.out.println(url);
		
		js.executeScript("alert('I am on the java page');");*/
		
		//Using JavaScriptUtil
		JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
		String title = jsUtil.getTitleByJS();
		System.out.println(title);
		
		String url = jsUtil.getUrlByJS();
		System.out.println(url);
		
	    jsUtil.generateAlertByJS("I am on the java page");
	
	    jsUtil.refreshBrowserByJS();
	    
	    String innerText = jsUtil.getInnerPageTextByJS();
	    System.out.println(innerText);
	    if(innerText.contains("Privacy Policy – Terms & Conditions")) {
	    	System.out.println("Passed");
	    }
	    
		
		
		
		
		
	}

}
