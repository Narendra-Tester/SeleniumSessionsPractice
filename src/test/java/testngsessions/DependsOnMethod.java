package testngsessions;

import org.testng.annotations.Test;

public class DependsOnMethod {

	@Test
	public void loginTest() {
		System.out.println("login test");
		int i=9/3;
	}
	
	@Test(dependsOnMethods = "loginTest")
	public void searchTest() {
		System.out.println("search test");
		//int i=9/0;
	}
	
	@Test(dependsOnMethods = {"searchTest" , "loginTest"})
	public void addToCartTest() {
		System.out.println("add to cart test");
	}

	
}
