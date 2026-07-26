package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsConcept {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		//1. ID - it is a uique attribute : can not be duplicate
		driver.findElement(By.id("input-firstname")).sendKeys("Narendra");
		
		//2. NAME - it can be unique attribute: can be duplicate
		driver.findElement(By.name("lastname")).sendKeys("Polawar");
		
		//3. CLASSNAME - it is not a unique attribute : can be duplicate 
		//Fragile, Risky, flaky 
		driver.findElement(By.className("form-control")).sendKeys("test@gmail.com"); 
		boolean isLogoExits = driver.findElement(By.className("img-responsive")).isDisplayed();
		System.out.println(isLogoExits);
		
		//4. XPATH - it is not an attribute : it is the address of the element in HTML DOM
		driver.findElement(By.xpath("//*[@id=\"input-telephone\"]")).sendKeys("9848458565");
		
		//5. CSS Selector - it is not an attribute :
		driver.findElement(By.cssSelector("#input-password")).sendKeys("test@123");
		
		//6. LINK TEXT : text of the link : it will works only for the links : its not an attaribute
		//htmltag: <a href=https://google.com class=test-google ForgottenPassword>
		//<a href="https://naveenautomationlabs.com/opencart/index.php?route=account/forgotten" class="list-group-item">Forgotten Password</a>
		//driver.findElement(By.linkText("Forgotten Password")).click();
		
		//7.PARTIAL LINK TEXT : partial text of the link : it will works only for the links : its not an attaribute
		//driver.findElement(By.partialLinkText("Forgotten")).click(); 
				
		//8.TAGNAME : html tag <h1 <a <input <div <button
		String headerValue = driver.findElement(By.tagName("h1")).getText();
		System.out.println(headerValue);
		if(headerValue.equals("Register Account")){
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
		
		
		
		
		
		
		
		
		
		
	}

}
