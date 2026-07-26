package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtils {
	//We avoid static, because we use static it doesnot support parallel execution 

     private WebDriver driver;
     
     /**
      * This method is used to init the driver on the basis of browserName. 
      * @param browserName
      * @return it returns the driver
      */
     public WebDriver initDriver (String browserName) {
    	 System.out.println("Browser Name : " + browserName);
    	 
    	 switch (browserName) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		case "safari":
			driver = new SafariDriver();
			break;
		default:
			System.out.println("Please provide the right browser : " + browserName);
			throw new BrowserException("Invalid Browser");
			
    	 }
    	 return driver;
    	  
     }
	
     /**
      * this is used to enter the url in the browser 
      * @param url
      */
     public void enterUrl(String url) {
    	 if(url == null) {
    		 throw new BrowserException("Invalid URL - url can not be null");
    	 }
    	 if(url.indexOf("http") != 0) {
    		 throw new BrowserException("Invalid URL - http or https is missing in the url");
    	 }
    	 
    	 driver.get(url);
     }
     
     /**
      * Get the page title and return
      * @return
      */
     public String getPageTitle(){
    	 String title = driver.getTitle();
    	 System.out.println("Page Title : "+ title);
    	 return title;
    	 }
	
     public String getPageUrl(){
    	 String url = driver.getCurrentUrl();
    	 System.out.println("Page url : "+ url);
    	 return url;
    	 }

     public void quitBrowser() {
    	 driver.quit(); 
     }
     
     public void closeBrowser() {
    	 driver.close();
     }
	
	
	
	
	
	
	
	
	

}
