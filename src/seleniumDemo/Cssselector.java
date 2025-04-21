package seleniumDemo;

public class Cssselector {

	public static void main(String[] args) {
		
		// this is called Cascading style sheets
		//Faster than Xpath
		//id - #
		//class name -  .
		//contains -  *
		//starts with - ^ 
		//ends with - $ 
		
		//Examples :
		//input[class='inputtext _58mg _5dba _2ph-'][id='u_0_j']
		// input#u_0_j
		//input.inputtext 
		//input[class=inputtext]
		//.inputtext         -- class name
		//#email             -- id 
		//input[id*='em']  --  this * acts as contains 
		//input[id^='em']  --- this ^	 acts as start-with 
		//input[id$='login']  --  this $ is for ends - with
		//input[type='text'][id='u_0_t']
		//class and id attributes can be given
		// #id.class.class#id
		// if there is space in class attribute value, it should be considered as 2  classes
		
		
		//"font:contains("password")"
		
		
		//parent child
		//  [class='datepicker-days'] [class='datepicker-switch']
		
		// for tr/td[2] - in css selector tr td:nth-child(2)
		//WebElement cell = driver.findElement(By.cssSelector("table#items tbody tr:nth-child(2) td"));
		
		//use the below to find the dist code in dist hierarchy
		//                 #grid_here>div.objbox tr:nth-child(2) td:nth-child(4)
		// Xpath of same   //*[@id="grid_here"]/div[2]/tr[2]/td[4]
	
		
	}

}
