package SeleniumSession;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForAlertJSPopup {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		
		//Normal
		/*WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Alert alt = wait.until(ExpectedConditions.alertIsPresent());
		//Above method checking the alert is present or not and also switching the focus to alert popup
		String text = alt.getText();
		System.out.println(text);
		alt.accept();*/
		
		//Using utils
		String text = waitForJSAlertAndAccept(5);
		System.out.println(text);

	}
	
	//For js popup - accept the alert
	public static String waitForJSAlertAndAccept(long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Alert alt = wait.until(ExpectedConditions.alertIsPresent());
		String text = alt.getText();
		alt.accept();
		return text;
	}
	
	//For js popup - dismiss the alert
	public static String waitForJSAlertAndDismiss(long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Alert alt = wait.until(ExpectedConditions.alertIsPresent());
		String text = alt.getText();
		alt.dismiss();
		return text;
	}
	
	//For js prompt popup - enter the value and accept
	public static String waitForJSPromptAlertAndEnterValue(String value , long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Alert alt = wait.until(ExpectedConditions.alertIsPresent());
		String text = alt.getText();
		alt.sendKeys(value);
		alt.accept();
		return text;
	}
}
