package SeleniumSession;

import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.SearchContext;

public class TopCastingOptions {

	public static void main(String[] args) {
		
		//1.CD driver = new CD : //Valid - Not recommended
		//FD =  new FD
		
		//ChromeDriver driver  = new ChromeDriver();
		//FirefoxDriver driver1 = new FirefoxDriver();
		
		//valid - Recommended
		//2.WD d = new CD();//Local Browser - execution
		//WebDriver driver = new ChromeDriver();
		//driver = new FirefoxDriver();
		//driver = new EdgeDriver();
		
		//Valid - Not Recommended
		//3.ChromiumDriver = new CD/ED
		//ChromiumDriver driver = new ChromeDriver();//Only chrome/edge
		//driver = new EdgeDriver();
		//driver = new FirefoxDriver();//NA
		
		//valid - Recommended 
		//4. WD d = new RemoteWebDriver()://selenium grid - run the test cases on remote machine : Server, docker, virtual machine, Cloud(AWS), Lambda Test ,Browser Stacks 
		//Remote execution
		//WebDriver driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		//Valid - Not Recommended
		//5. SearchContext d = new ChromeDriver();
		//SearchContext d = new ChromeDriver();
		
		//Valid - Not Recommended
		//6. SearchContext d = new Remote webdriver//Not recommend
		//SearchContext driver = new RemoteWebDriver(remoteAddress, capabilities);
		
		//valid - Recommended
		//7. RWD d = new CD
		//RemoteWebDriver driver = new ChromeDriver();//Loacl
		//driver = new FirefoxDriver();
		//driver = new EdgeDriver();
		
		
		
		
		
		
		
		
		
		

	}

}
