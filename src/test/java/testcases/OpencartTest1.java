package testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class OpencartTest1 extends BaseTest {
	
	@Test(priority=1)
	public void titleTest() {
		String title = driver.getTitle();
		Assert.assertEquals(title, "Account Login");
	}
	
	@Test(priority=2)
	public void urlTest() {
		String url = driver.getCurrentUrl();
		Assert.assertTrue(url.contains("route=account/login"));
	}
	
	@Test(priority=3)
	public void isLogoExits() {
		Assert.assertTrue(driver.findElement(By.cssSelector("img[alt='naveenopencart']")).isDisplayed());
	}
	
	

}
