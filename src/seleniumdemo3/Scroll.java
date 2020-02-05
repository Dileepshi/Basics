package seleniumdemo3;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Scroll {

	@Test
	public void scrollpage() throws Throwable {
		// javascript executor is an interface helps to run javascript in
		// selenium
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver79.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://jqueryui.com");
		Thread.sleep(5000);
		((JavascriptExecutor) driver).executeScript("scroll(0,400)");

	}

}
