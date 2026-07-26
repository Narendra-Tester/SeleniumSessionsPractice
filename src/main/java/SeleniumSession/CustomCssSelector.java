package SeleniumSession;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomCssSelector {

	static WebDriver driver;
	public static void main(String[] args) {
		
				driver = new ChromeDriver();
				
				driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
				
				driver.findElement(By.cssSelector("#input-email")).sendKeys("Narendra@gmail.com");
				
				//CSS - Cascaded style sheet 	
				//1. Id :
				//#id 
				//tagname#id
				//input#input-email
				
				//2. Class :
				// .class or  tag.class
				// .form-control
				// input.form-control
				// .img-responsive
				// img.img-responsive
				driver.findElement(By.cssSelector(".img-responsive")).isDisplayed();
				driver.findElement(By.cssSelector("img.img-responsive")).isDisplayed();
				
				//3. Multiple classes :
				// c1.c2.c3.c4.......cn or tag.c1.c2.c3.c4.....cn
				// .btn.btn-primary --><input class="btn btn-primary">
				// or input.btn.btn-primary
				
				// Application Link - https://app.hubspot.com/login
				// .TextInput__StyledInput-dZxQPg.eaGEy --> <input class="TextInput__StyledInput-dZxQPg eaGEy" >
				// or input.TextInput__StyledInput-dZxQPg.eaGEy
				
				//4. id + class :
				// #id.class
				// .class#id
				//tag.class#id --> input.form-control#input-email
				//or tag#id.class --> input#input-email.form-control
				
				//5. Other attaribute :
				// tag[attr='value']
				// input[name='firstname']
				// input[placeholder='First Name']
				
				// Difference between css and x-path
				// css - input[name='firstname'] ---- x-path - //input[@name='firstname']
				
				//6. Multiple attribute :
				// tag[attr1='value'][attr2='value'][attr3='value'].......
				// input[placeholder='First Name'][name='firstname']
				// input[type='tel'][name='telephone'][placeholder='Telephone']
				// input[type='tel'][name='telephone'][placeholder='Telephone']#input-telephone
				// input[type='tel'][name='telephone'][placeholder='Telephone']#input-telephone.form-control
				// #input-telephone.form-control[type='tel'][name='telephone'][placeholder='Telephone']
				// input[type='submit'][value='Continue']
				
				driver.findElement(By.cssSelector("input[type='submit'][value='Continue']")).click();
				
				//7. Text : is not supported in selenium
				
				//8. Contains : ( *= )
				// tag[attr *='value']
				// input[placeholder *='First']
				//  input[id *='firstname']
				
				//<input id="automation_123">
				//<input id="automation_345">
			    //<input id="automation_567">
				//<input id="automation_945">
				
				//input[id *='automation_']
				
				//9. Startwith : ( ^= )
				// tag[attr ^='value']
				// input[id ^='input-firstname']
				// input[placeholder ^='Last']
				
				
				//10. Endswith : ( $= )
				// tag[attr $='value]
				// input[placeholder $='Last Name']
				// input[placeholder $='Name']
				// a[href $='recurring']
				
				// 11.parent to child : ( > )
				// Orange HRM app
				// select#Form_getForm_Country > option -->233 option --> direct child element
				// select#Form_getForm_Country option --> direct + indirect both child element
				// naveenautomation - register page
				// form.form-horizontal > div --> 1
				// form.form-horizontal  div --> 19
				
				
				//12. Indexing in css :
				// Orange HRM app - country dropdown
				// select#Form_getForm_Country > option:nth-of-type(10) -->10th element
				// select#Form_getForm_Country > option:nth-of-type(1)  -->1st elememt
				// select#Form_getForm_Country > option:nth-of-type(n)  -->all elememt
				// select#Form_getForm_Country > option:first-child  -->1st child elememt
				// select#Form_getForm_Country > option:last-child  -->last child elememt
				// select#Form_getForm_Country > option:nth-child(5) -->5th child element
				// select#Form_getForm_Country > option:nth-last-child(3) -->from last fetch the 3rd child element
				// select#Form_getForm_Country > option:nth-last-child(n) --> all the elements 
				// select#Form_getForm_Country > option:nth-of-type(4n)  -->4th child elememt(4X) --> 4 8 12 16 .....
				// select#Form_getForm_Country > option:nth-of-type(2n)  -->2th child elememt(2X) --> 2 4 6 8 ....
				// select#Form_getForm_Country > option:nth-of-type(2n-1)  -->odd number child elememt
				// select#Form_getForm_Country > option:nth-child(even) --> even number child elememt
				// select#Form_getForm_Country > option:nth-child(odd) --> odd number child elememt
				
				//13. child to parent/ancestor : backward traversing --> NA
				
				//14. sibling : Only following sibling is possible/supported -
				// label[for='input-email'] + input[id='input-email'] -->naveen automation app
				// option[value='Afghanistan']+option -->orange HRM app -->immediate following sibling
				// option[value='Afghanistan'] ~ option --> all the following siblings --> "~" - Twiddle or Squiggle(Tilde)
				
				//15. Commas in css( , )
				// input#input-email,input#input-password,img.img-responsive --> 3 elements 
				
				//16. "Not" in css :
				// input.form-control:not(input[name='search']) --> naveen auto ragister page
				
				
				//Differnece between x-path vs CSS
				//Parameters              X-path           CSS
			    //1.Syntax                Complex           Easy/medium
				//2.Performance           Good              Good+
				//3.Text                  Yes               No
				//4.Sibling               Yes               Limited(Following)
				//5.Child to parent       Yes				No
				//6.Parent to child		  Yes				No
				//7.Backward traversing   Yes				No
				//8.Index                 Yes               Yes(+1)
				//9.Not                   Yes			    Yes
				//10.Comma/union		  Yes				Yes
				//11.Endswith			  No                Yes
				//12.Contains             Yes				Yes
				//13.Starswith            Yes               Yes
				//14.Space				  Yes				No
				
				//15.SVG                  Yes               Limited
				//16.Shadow DOM           No                Yes
				//17.Relative Locator     Yes				Yes
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				

	}

}
