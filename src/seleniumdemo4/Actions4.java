package seleniumdemo4;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Actions4 {

	@Test
	public void act() throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver_win3\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("http://www.google.com");
	   

		driver.manage().window().maximize();
		Thread.sleep(5000);

		WebElement copyData = driver.findElement(By.xpath(".//input[@value='Google Search']"));
		WebElement pasteData = driver.findElement(By.xpath(".//input[@name='q']"));

		Actions actions = new Actions(driver);

// Copy some text from a point and paste it at a point
		actions.keyDown(copyData, Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).perform();
		//actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		Thread.sleep(5000);
		actions.keyDown(pasteData, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	}

}
