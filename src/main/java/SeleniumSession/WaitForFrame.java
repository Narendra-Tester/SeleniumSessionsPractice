package SeleniumSession;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class WaitForFrame {

    static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
 
		driver = new ChromeDriver();
		
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		

		By image = By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']");
		By frameLocator = By.xpath("//iframe[contains(@id,'frame-one')]");
		By title = By.id("RESULT_TextField-1");
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.waitForElementVisible(image, 10).click();
		
		//Normal 
		/*WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));*/
		//Using util
		waitForFrameAndSwitchToIt(frameLocator, 10);
		
		eleUtil.waitForElementVisible(title, 5).sendKeys("Narendra Automation");
		
		driver.switchTo().defaultContent();
		
		String header = driver.findElement(By.cssSelector(".details__form-preview-title")).getText();
        System.out.println(header);
	}
	
	//Wait & Frame using By Loactor
	public static void waitForFrameAndSwitchToIt(By frameLocator , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameLocator));
	}

	//Wait & Frame using frame index
	public static void waitForFrameAndSwitchToIt(int frameIndex , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIndex));
	}
	
	//Wait & Frame using name or id
	public static void waitForFrameAndSwitchToIt(String frameIdOrName , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIdOrName));
	}
	
	//Wait & Frame using webelement
	public static void waitForFrameAndSwitchToIt(WebElement frameElement , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
	}

}
