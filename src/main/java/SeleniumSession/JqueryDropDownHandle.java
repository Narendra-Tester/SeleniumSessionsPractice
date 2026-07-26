package SeleniumSession;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JqueryDropDownHandle {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");		

		driver.findElement(By.id("justAnInputBox")).click();
		
		Thread.sleep(4000);
		
		/*List<WebElement> ChoicesList = driver.findElements(By.xpath("(//div[@class='comboTreeDropDownContainer'])[1]//li/span[@class='comboTreeItemTitle']"));
		
		System.out.println("Total Choises : "+ChoisesList.size());
		
		for(WebElement e : ChoicesList) {
			String ChoicesListText = e.getText();
			System.out.println(ChoicesListText);
			if(ChoicesListText.trim().equals("choice 7")) {
				e.click();
				break;
			}
		}*/
		By choices = By.xpath("(//div[@class='comboTreeDropDownContainer'])[1]//li/span[@class='comboTreeItemTitle']");
		
		//TC1:Single selection
		selectChoice(choices, "choice 3");
		
		//TC2:Multiple selection - choice 2,choice 3,choice 7,choice 6 2 1
		//selectChoice(choices, "choice 2","choice 3","choice 7","choice 6 2 1");
		
		//TC3: All selection
		//selectChoice(choices, "all");
		
	}
	
	//TC1: Single selection - "choice 2"
	//TC2: Multiple selection - choice 2,choice 3,choice 7,choice 6 2 1
	//TC3: All selection
	
	/**
	 * This method is able to handle 3 use cases:
	 * 1. Single selection - "choice 2"
	 * 2. Multiple selection - choice 2,choice 3,choice 7,choice 6 2 1
	 * 3. All choices selection - please pass the value as : "all", example - selectChoice(choices, "all");
	 * @param locator
	 * @param choiceValue
	 */
	//To create the above comment - /** and press enter
	
	
	
	public static void selectChoice(By locator, String... choiceValue) {//to make string array simply add ... next to String
				
		List<WebElement> choicesList = driver.findElements(locator);
		System.out.println("Total Choises : "+choicesList.size());
		
		if(choiceValue[0].trim().toLowerCase().contains("all")) {
			//select all choices
			for(WebElement e: choicesList) {
				e.click();
			}
		}
		else {
		for(WebElement e : choicesList) {
			String choicesListText = e.getText();
			System.out.println(choicesListText);
			
			for(String value : choiceValue ) {
			if(choicesListText.trim().equals(value)) {
				e.click();
				break;}
			}
		  }
		}
	}
	
	
	

}
