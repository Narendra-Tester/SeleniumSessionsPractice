package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadPopupHandle {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://practice.expandtesting.com/upload");
		Thread.sleep(3000);
		
		driver.findElement(By.id("fileInput")).sendKeys("C:\\Users\\DELL\\Downloads\\document upload resolved 1.png");
		
		

	}

}
