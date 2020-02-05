package seleniumdemo4;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseOver2 {

	@Test
	public void test() throws Exception {
		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver79.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mdbootstrap.com/docs/jquery/forms/multiselect/");
		driver.findElement(By.xpath("//*[@id='basic-example']/section[1]/div/div/div/input")).click();
		Thread.sleep(1000);
		WebElement ele=driver.findElement(By.xpath("//*[@id='basic-example']/section[1]/div/div/div/ul/li/span"));

		Actions builder = new Actions(driver);
		builder.moveToElement(ele).keyDown(Keys.CONTROL).click().keyUp(Keys.CONTROL).build().perform();
	}

}
