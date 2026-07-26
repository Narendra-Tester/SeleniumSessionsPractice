package SeleniumSession;

public class WaitConcept {

	public static void main(String[] args) {
	
		//Script --sync/wait--> application
		
		//Wait:
		//1.Static wait: java : Thread.sleep(5000)--script wait for 5 sec
		//2.Dynamic wait: selenium : wait is 5 sec -->if element found in 2 sec --> 3 sec will cancelled
		          //2.1 Implicit wait : not recommended
		          //2.2 Explicit wait
		               //2.2.1 Webdriver wait
		               //2.2.2 Fluent wait
		
		//Wait(I):until(); <----fluentWait(c):until(){} + othermethods <--webdriver wait(c): no method + inherited methods
		
		//Top casting 
		//Car c = new BMW();

	}

}
