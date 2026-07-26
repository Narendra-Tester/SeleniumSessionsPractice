package SeleniumSession;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSAlertPopUpHandling {

	    static WebDriver driver;
		
		public static void main(String[] args) throws InterruptedException {
			
			//Java Script PopUp- modal dialouge
			//1. alert - text with ok
			//2. prompt- text filed with cancel/ok
			//3. confirm- are you sure? with cancel/ok
			
			//1.Java Script Popup - 
			//On the page inspect/f12 and then go to console and write like -alert('Narendra Automation'); and click on enter and show the JS popup
			
			//2.Java Script Prompt popup-
			//On the page inspect/f12 and then go to console and write like -prompt('Enter Username'); and click on enter and show the JS prompt popup
	 
			//3.confirmation popup 
			//-confirm('are you sure want to confirm')
			
			driver = new ChromeDriver();
			
			driver.get("https://the-internet.herokuapp.com/javascript_alerts");
			Thread.sleep(4000);
			
			//1.
			/*driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
			Alert alt = driver.switchTo().alert();//only for js popup
			String text = alt.getText();
			System.out.println(text);
			//alt.accept();//Click on ok button
			alt.dismiss();*/
			
			//2.
			/*driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
			Alert alt = driver.switchTo().alert();
			String text = alt.getText();
			System.out.println(text);
			//alt.accept();//Click on ok button
		    alt.dismiss();//Click on cancel button*/
		    
		    //3.
			driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
			Alert alt = driver.switchTo().alert();
			String text = alt.getText();
			System.out.println(text);
			alt.sendKeys("Narendra Polawar");
			alt.accept();
		    
		    
		    
		    

	}

}
