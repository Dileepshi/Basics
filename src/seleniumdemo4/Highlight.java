package seleniumdemo4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import library.HighlightHelper;

public class Highlight {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		WebElement username = driver.findElement(By.xpath(".//*[@id='email']"));
		HighlightHelper.highLightElement(driver, username);
		username.sendKeys("Dils");

		WebElement password = driver.findElement(By.xpath(".//*[@id='pass']"));
		HighlightHelper.highLightElement(driver, password);
		password.sendKeys("pass");

	}

}
