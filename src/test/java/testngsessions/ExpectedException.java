package testngsessions;

import org.testng.annotations.Test;

public class ExpectedException {

	
	@Test(expectedExceptions = {ArithmeticException.class , NullPointerException.class})
	public void loginTest() {
		System.out.println("login test");
		try{int i=9/0;}//AE 
		catch(ArithmeticException e){System.out.println("BYE!!!!");}
	}
	
	@Test(expectedExceptions = Exception.class)
	public void searchTest() {
		System.out.println("search test");
		int i=9/0;
	}
	
	@Test(expectedExceptions = Exception.class)
	public void addToCartTest() {
		System.out.println("add to cart test");
		int i=9/0;
	}
	
	
	
	
	
}
