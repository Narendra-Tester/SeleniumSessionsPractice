package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionsSignature {

    static WebDriver driver;
	
    public static void main(String[] args) throws InterruptedException {
	
	driver = new ChromeDriver();
	
	driver.get("https://signature-generator.com/draw-signature/");
	
	Thread.sleep(3000);
	
	WebElement convas = driver.findElement(By.id("signature-pad"));
	
	Actions act = new Actions(driver);
	Action mySignature = act.click(convas)
	     .moveToElement(convas, 30, 10)
	        .clickAndHold(convas)
	           .moveToElement(convas, -200, -50)
		          .moveByOffset(50, -50)
		          .moveByOffset(50, -50)
		          .moveByOffset(3, 3)
		          .release(convas)
		          .build();
	
	mySignature.perform();
		

	}

}
