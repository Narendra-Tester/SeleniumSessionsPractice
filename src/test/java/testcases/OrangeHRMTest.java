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

import base.BaseTest;

public class OrangeHRMTest extends BaseTest{

     
	//We can create a base class for the BeforeTest and AfterTest
	@Test(priority=1)
	public void titleTest() {
		String title = driver.getTitle();
		Assert.assertEquals(title, "Contact Sales | Get in Touch | HR Software | HRMS");
	}
	
	@Test(priority=2)
	public void urlTest() {
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("contact-sales"));
	}
	
	
	
	
	
	
	
	
	
	
}
