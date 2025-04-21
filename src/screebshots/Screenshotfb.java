package screebshots;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import library.Utility;

public class Screenshotfb {
	@Test
	public void openfb() throws Exception {
		System.setProperty("webdriver.chrome.driver", 
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		 DesiredCapabilities capabilities = DesiredCapabilities.chrome();
	

		capabilities.setCapability(CapabilityType.TAKES_SCREENSHOT,false);
		WebDriver driver = new ChromeDriver(capabilities);
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Utility.capture(driver, "Start");
		driver.findElement(By.cssSelector("input#email")).sendKeys("Automation");
		Utility.capture(driver, "endshot");

	}

}
