package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandle {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
 
		driver = new ChromeDriver();
		
		driver.get("https://www.londonfreelance.org/courses/frames/index.html");
		
		//Need to switch to frame
		//By using index value  - example total 3 frames on the page so index value is 2
		//driver.switchTo().frame(2);
		
		//By using name of the frame
		//driver.switchTo().frame("main");
		
		//By using frameElement 
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@src='top.html']")));
		
		String text = driver.findElement(By.tagName("h2")).getText();
		
		System.out.println(text);
		
		
		
		
		
		
		
		
	}

}
