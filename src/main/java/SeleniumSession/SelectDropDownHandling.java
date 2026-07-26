package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandling {

	static WebDriver driver;
	public static void main(String[] args) {
		
		//Dropdown - html tag - <select>
		//use select class in selenium
		
		driver = new ChromeDriver();
		driver.get("https://orangehrm.com/en/contact-sales");	
		
		/*By country = By.id("Form_getForm_Country");
		WebElement countryEle = driver.findElement(country);
		
		Select s = new Select(countryEle);
		//Selecting the value using "Index"
		s.selectByIndex(5);//only we use when dropdown are simple like month - may
		
		//Select by visble text -
		s.selectByVisibleText("Germany");
		
		//Select by value - 
		s.selectByValue("Brazil");
		
		By noOfEmp = By.id("Form_getForm_NoOfEmployees");
		WebElement noOfEmpEle = driver.findElement(noOfEmp);
		
		Select s1 =  new Select(noOfEmpEle);
		s1.selectByVisibleText("200 - 1,000");*/
		
		//1 Drpdown - 1 selectclass obj
		//5 dd - 5 sc obj
		//20 dd - 20 sc obj
		
		By country = By.id("Form_getForm_Country");
		By noOfEmp = By.id("Form_getForm_NoOfEmployees");
		
		/*doDropdownSelectByIndex(country,10);
		doDropdownSelectByIndex(noOfEmp,3);
		
		doDropdownSelectByVisbleText(country,"India");*/
		
		//Using element util
		ElementUtil eleutil = new ElementUtil(driver);
		eleutil.doDropdownSelectByIndex(country, 5);
		eleutil.doDropdownSelectByValue(country, "India");
		eleutil.doDropdownSelectByVisbleText(noOfEmp, "200 - 1,000");
		

	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static void doDropdownSelectByIndex(By locator, int index) {
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);
	}
	
	public static void doDropdownSelectByVisbleText(By locator, String visibleText) {
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(visibleText);
	}
	
	public static void doDropdownSelectByValue(By locator, String value) {
		Select select = new Select(getElement(locator));
		select.selectByValue(value);
	}
	
	

}
