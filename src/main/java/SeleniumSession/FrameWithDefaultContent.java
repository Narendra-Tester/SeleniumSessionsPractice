package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameWithDefaultContent {

static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
 
		driver = new ChromeDriver();
		
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']")).click();
		Thread.sleep(5000);
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
		
		driver.findElement(By.xpath("//input[@id='RESULT_TextField-1']")).sendKeys("Automation title");
		
		driver.switchTo().defaultContent();
		
		String header = driver.findElement(By.cssSelector(".details__form-preview-title")).getText();
		System.out.println(header);

	}

}
