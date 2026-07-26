package SeleniumSession;

public class NaveenOpenCartTest {

	public static void main(String[] args) {
		
		BrowserUtils brutil = new BrowserUtils();
		
		brutil.initDriver("chrome");
		brutil.enterUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        
		String acttitle = brutil.getPageTitle();
        if(acttitle.equals("Account Login")) {
        	System.out.println("Title is correct : Passed");
        }
        else {
        	System.out.println("Title is not correct : Failed");
        }
        
        String actualUrl = brutil.getPageUrl();
        if(actualUrl.contains("?route=account/login")) {
        	System.out.println("Login page url is correct : Passed");
        }
        else {
        	System.out.println("Login page url is not correct : Failed");
        }
        
        brutil.quitBrowser();
	}

}
