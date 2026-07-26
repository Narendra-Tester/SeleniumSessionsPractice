package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalImages {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		//Total images on the page
		
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(50000);
		
		List<WebElement> allimages = driver.findElements(By.tagName("img"));
		int imagescount = allimages.size();
		System.out.println("Total images on the page are : "+imagescount);

	}

}
