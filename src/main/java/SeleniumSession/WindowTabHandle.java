package SeleniumSession;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowTabHandle {

	public static void main(String[] args) throws InterruptedException {
        
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://orangehrm.com/contact-sales");//parent window
		Thread.sleep(3000);
		
		String orangeHRMWindowId = driver.getWindowHandle();
		
		//driver.switchTo().newWindow(WindowType.TAB);//newly added in selenium 4.x
		//or method 
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.get("https://www.google.com/");
		
		System.out.println(driver.getTitle());
		
		driver.close();
		
		driver.switchTo().window(orangeHRMWindowId);
		
		System.out.println(driver.getTitle());
		

	}

}
