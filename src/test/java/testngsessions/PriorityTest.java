package testngsessions;

import org.testng.annotations.Test;

public class PriorityTest {
	
	//We can also give -1,1,0 types of priority
	//If we assign same priority to different test cases it will alphabatically run
	//If we doesnt assign priority it will run alphabetically
	//default priority =0
	
	
	@Test(priority=1)
	public void loginTest() {
		System.out.println("login test");
	}
	
	@Test(priority=2)
	public void searchTest() {
		System.out.println("search test");
	}
	

	@Test(priority=3)
	public void addToCartTest() {
		System.out.println("add to cart test");
	}
	
	
	@Test(priority=5)
	public void orderTest() {
		System.out.println("order test");
	}
	
	@Test(priority=4)
	public void productTest() {
		System.out.println("product Test");
	}
	
	@Test(priority=6)
	public void forgetPassTest() {
		System.out.println("forget Pass Test");
	}
	
	
	

}
