package seleniumdemo4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Actions2 {
	
	// draganddrop
	// draganddropby
	//clickandhold(source).movetoelement(destination).release().build().perform();
	//movetoelement
	//contextclick 	
	
	
	@Test
	public void test() {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://www.google.com");
		 
		driver.manage().window().maximize();
		 
		Actions act=new Actions(driver);
		 
		act.contextClick(driver.findElement(By.xpath("//a[@href='https://www.google.com/setprefs?sig=0_Wzz5lSCYejSqk4_MKmaPt2mKg6M%3D&hl=hi&source=homepage&sa=X&ved=0ahUKEwjInO28t9rlAhVCiXAKHXsBBw0Q2ZgBCA4']")))
		.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_UP).sendKeys(Keys.ENTER).build().perform();
//Note- Any method of Actions class we need to call perform () method otherwise we will get an exception. 
		//If we have series of action in our script using Actions class then we have to call build().perform() method.
	}


}
