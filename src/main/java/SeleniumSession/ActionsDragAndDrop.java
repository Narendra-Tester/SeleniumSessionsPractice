package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDragAndDrop {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		
		By eleSource = By.id("draggable");
		By eleDestination = By.id("droppable");
		
		Actions act = new Actions(driver);
		
		/*act
		    .dragAndDrop(driver.findElement(eleSource), driver.findElement(eleDestination))
		            .perform();*/
		
		act
		   .clickAndHold(driver.findElement(eleSource))
		          .moveToElement(driver.findElement(eleDestination))
		                 .release()
		                     .build()
		                        .perform();
		

	}

}
