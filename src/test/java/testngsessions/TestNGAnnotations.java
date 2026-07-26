package testngsessions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotations {
	
	//Global pre-conditions
	//Pre-conditions
	//test cases : test steps + assertions (expected vs actual)
	//tear down : close / quit the browser
	//@keyword
	
	//1
	@BeforeSuite
	public void startAppServer() {
		System.out.println("BS - start the app server");
	}
	
	//2
	@BeforeTest
	public void createUser() {
		System.out.println("BT - create the test user");
	}
	
	//3
	@BeforeClass
	public void launchBrowser() {
		System.out.println("BC - launch the browser");
	}
	
	//4 //7 //10
	@BeforeMethod
	public void loginToApp() {
		System.out.println("BM - login to  the app");
	}
	
	//11
	@Test
	public void searchTest() {
		System.out.println("search test");
	}
	
	//5
	@Test
	public void addToCartTest() {
		System.out.println("add to cart test");
	}
	
	//8
	@Test
	public void orderTest() {
		System.out.println("order test");
	}
	
	//6 //9 //12
	@AfterMethod
	public void logout() {
		System.out.println("AM - logout");
	}
	
	//13
	@AfterClass
	public void closeBrowser() {
		System.out.println("AC - close browser");
	}
	
	//14
	@AfterTest
	public void deleteUser() {
		System.out.println("AT - delete test user");
	}
	
	//15
	@AfterSuite
	public void stopAppServer() {
		System.out.println("AS - stop app server");
	}
	
	
	
	
	
	

}
