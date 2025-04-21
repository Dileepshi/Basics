package seleniumdemo4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;



public class Actions2 {
	
	// draganddrop
	// draganddropby
	//clickandhold(source).movetoelement(destination).release().build().perform();
	//movetoelement
	//contextclick 	
	
	
	@Test
	public void test() {
		
		//System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
	//	ChromeOptions chromeOptions = new ChromeOptions();

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();
		
		
		driver.get("http://www.google.com");
		 
		driver.manage().window().maximize();
		 
		Actions act=new Actions(driver);
		 
		act.moveToElement(driver.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div/div[2]/input")))
		.keyDown(Keys.SHIFT).sendKeys("Dileep").keyUp(Keys.SHIFT).build().perform();
//Note- Any method of Actions class we need to call perform () method otherwise we will get an exception. 
		//If we have series of action in our script using Actions class then we have to call build().perform() method.
	}


}
