package seleniumdemo4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Actions3 {

	@Test
	public void test() {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver83.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("http://www.google.com");

		driver.manage().window().maximize();
		
		
       // this will select all the links on the page
		driver.findElement(By.className("gb_g")).sendKeys(Keys.chord(Keys.CONTROL , "a"));
		//or
		//driver.findElement(By.className("gb_g")).sendKeys(Keys.chord(Keys.CONTROL + "a"));
	
       
	}
	@Test(enabled=false)
	public void test1() {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver83.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("http://www.google.com");

		driver.manage().window().maximize();
		
		//WebElement google =driver.findElement(By.className("gb_g"));

		Actions act=new Actions(driver);
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
       
	}


}
