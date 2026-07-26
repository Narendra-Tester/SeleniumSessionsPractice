package SeleniumSession;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDrpDownOptions {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://orangehrm.com/en/contact-sales");
		 
		By country = By.id("Form_getForm_Country");
		/*WebElement countryEle = driver.findElement(country);
		
		Select s = new Select(countryEle);
		
		List<WebElement> countryOptionsList = s.getOptions();
		System.out.println("The total options are :" + countryOptionsList.size());
		
		for(WebElement e : countryOptionsList) {
			String text = e.getText();
			System.out.println(text);
		}*/

		List<String> countryOptions = getDropDownOptionsTextList(country);
		System.out.println(countryOptions);//[adqas, wd2we, werwe,.......] -->233 texts
		
		//Assertions to check the selctive country names are availabel or not
		/*List<String> expectedCountryList = new ArrayList<String>();
		expectedCountryList.add("India");
		expectedCountryList.add("Japan");
		expectedCountryList.add("Brazil");*/
		
		List<String> expectedCountryList = Arrays.asList("India","Japan","Brazil");
		
		if(countryOptions.containsAll(expectedCountryList)){
			System.out.println("The expected country list is present in the dropdown");
		}
		else {System.out.println("The expected country list is not present in the dropdown");}
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static int getDroDownOptionsCount(By locator) {
		Select select = new Select(getElement(locator));
		return select.getOptions().size();
	}
	
	public static List<String> getDropDownOptionsTextList(By locator) {
		Select select = new Select(getElement(locator));
		List<WebElement> optionsList = select.getOptions();
		List<String> optionsTextList = new ArrayList<String>();//pc=0 , vc= 10 []
		for(WebElement e : optionsList) {
			String text = e.getText();
			optionsTextList.add(text);
		}
		return optionsTextList;
		
	}

}
