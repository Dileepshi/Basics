package seleniumdemo2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class verifytitle {

	@Test
	public void title_verify() {
		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://learn-automation.com/");
		String pagetitle = driver.getTitle();
		String expected_title = "Selenium WebDriver tutorial - Selenium WebDriver tutorial Step by";
		Assert.assertEquals(pagetitle, expected_title);
		// or
		// Assert.assertTrue(pagetitle.contains("Selenium WebDriver tutorial"));
		String source = driver.getPageSource();
		Assert.assertTrue(source.contains("Selenium WebDriver tutorial"));
		driver.quit();
	}

	@Test
	public void test1() {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver79.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://accounts.google.com/signup");
		driver.findElement(By.xpath("//span[@class='RveJvd snByac']")).click();
		String error = driver
				.findElement(By.xpath("//div[@class='m6Azde DbQnIe OcVpRe']//div[1]//div[1]//div[2]//div[2]//div[1]"))
				.getText();
		// or - String error= driver.findElement(By.xpath("//div[@class='m6Azde DbQnIe
		// OcVpRe']//div[1]//div[1]//div[2]//div[2]//div[1]")).getAttribute("innerHTML");

		System.out.println("Error is " + error);
	}
}
