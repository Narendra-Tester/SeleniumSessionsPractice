package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OpencartTest {

	 WebDriver driver;
	
	//@BeforeTest //-- Runs only one time
	@BeforeMethod //-- Runs equal to no. of test cases
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
	}
	
	@Test
	public void titleTest() {
		String title = driver.getTitle();
		Assert.assertEquals(title, "Account Login");
	}
	
	@Test
	public void urlTest() {
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("route=account/login"));
	}
	
	@Test
	public void isLogoExits() {
		Assert.assertTrue(driver.findElement(By.cssSelector("img[alt='naveenopencart']")).isDisplayed());
	}
	
	//@AfterTest
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
}
