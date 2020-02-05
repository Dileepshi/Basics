package seleniumdemo3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Frame {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver79.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.goibibo.com/");
		//driver.findElement(By.xpath(".//a[@id='get_sign_up']")).click();
		System.out.println(driver.findElements(By.tagName("iframe")).size());
		// driver.switchTo().frame(0);
		driver.switchTo().frame("authiframe");
		driver.findElement(By.xpath(".//input[@id='authMobile']")).sendKeys("hello");
		driver.switchTo().defaultContent();

	}

}
