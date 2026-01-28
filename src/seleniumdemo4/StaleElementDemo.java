package seleniumdemo4;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class StaleElementDemo {
	
	//1.Stale Element means an old element or no longer available element.
	// 2.There might be elements on a page which gets refreshed by AJAX calls. here DOM (document object model) would have
	// created the id of the element (ex:13334343) , where when it gets refreshed DOM wil not be able to find the id and element gets stale 
	
	@Test
	public void testMethod() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver83.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://learn.letskodeit.com/p/practice");
		WebElement checkboxElement = driver.findElement(By.id("bmwcheck"));
		
		// here DOM gets cleared. So make sure the instance of the object is there before it is used
		driver.get(driver.getCurrentUrl());
		checkboxElement.click();
	}
}