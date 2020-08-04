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
	public void act() {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver83.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("http://www.google.com");

		driver.manage().window().maximize();

		WebElement copyData = driver.findElement(By.xpath("//*[@id='prm']/div/span"));
		WebElement pasteData = driver.findElement(By.xpath("//*[@id='tsf']/div[2]/div[1]/div[1]/div/div[2]/input"));

		Actions actions = new Actions(driver);

// Copy some text from a point and paste it at a point
		actions.keyDown(copyData, Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		actions.keyDown(pasteData, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	}

}
