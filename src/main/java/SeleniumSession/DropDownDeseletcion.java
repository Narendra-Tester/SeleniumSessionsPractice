package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownDeseletcion {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://html.com/attributes/select-multiple/");
		
		//Select tag with multiple attribute must be there
		
		Select select = new Select(driver.findElement(By.xpath("//select")));
		
		select.selectByValue("American");
		select.selectByValue("Chilean");
		select.selectByValue("James's");
		select.selectByValue("Lesser");
		
		Thread.sleep(2000);
		
		select.deselectByValue("Chilean");
		select.deselectByValue("Lesser");
		
		Thread.sleep(2000);
		
		select.selectByValue("Chilean");
		select.selectByValue("Lesser");
		
		Thread.sleep(2000);
		
		select.deselectAll();
		
		
	}

}
