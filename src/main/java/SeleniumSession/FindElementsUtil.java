package SeleniumSession;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsUtil {
	
	static WebDriver driver;

	public static void main(String[] args) {
		 
		driver = new ChromeDriver();
		
		driver.get("https://orangehrm.com/en/contact-sales");
		
		//List<WebElement> alllinks = driver.findElements(By.tagName("a"));
		//List<WebElement> options = driver.findElements(By.xpath("//select[@name='Country']/option"));
		//List<WebElement> allimages = driver.findElements(By.tagName("img"));
	
		By links = By.tagName("a");
		By options = By.xpath("//select[@name='Country']/option");
		By image = By.tagName("img");
		
		//int totallinks = getElements(links).size();
		//int totaloptions = getElements(options).size();
		//int totalimages = getElements(image).size();
		
		int totallinks =  totalcount(links);
		int totaloptions =  totalcount(options);
		int totalimages =  totalcount(image);
		
		System.out.println(totallinks);
		System.out.println(totaloptions);
		System.out.println(totalimages);
		
		List<String> linksTextLink = getElementsTextList(links);
		System.out.println(linksTextLink);
		
		List<String> optionstextList = getElementsTextList(options);
		System.out.println(optionstextList);
		
		
	}
	
	public static List<String> getElementsTextList(By locator) {
		List<WebElement> eleList = getElements(locator);
		List <String>eleTextList = new ArrayList<String>();//vc=10; pc=0;
		for( WebElement e : eleList) {
			String text = e.getText();
			if(text.length() != 0) {
				eleTextList.add(text);
			}
		}
		return eleTextList;
	}
	
	
	
	public static int totalcount(By locator) {
		 return getElements(locator).size();
	}
	
	
	
	public static List<WebElement> getElements(By loacator) {
		return driver.findElements(loacator);
	}

}
