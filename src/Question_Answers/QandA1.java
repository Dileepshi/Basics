package Question_Answers;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class QandA1 {

	// how to create Xpath for SVG element
	// //*[local-name()='svg']
	WebDriver driver;

	@Test
	public void test() {

		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get(
				"https://www.google.com/search?q=corona+cases+in+india&rlz=1C1CHBD_enIN869IN869&ei=2OMJZNOPLrGGz7sP8se7-A0&ved=0ahUKEwjT26jH_s79AhUxw3MBHfLjDt8Q4dUDCA8&uact=5&oq=corona+cases+in+india&gs_lcp=Cgxnd3Mtd2l6LXNlcnAQAzIKCAAQRxDWBBCwAzIKCAAQRxDWBBCwAzIKCAAQRxDWBBCwAzIKCAAQRxDWBBCwAzIKCAAQRxDWBBCwAzIKCAAQRxDWBBCwAzIKCAAQRxDWBBCwAzIKCAAQRxDWBBCwA0oECEEYAFAAWABgpgFoAXABeACAAQCIAQCSAQCYAQDIAQjAAQE&sclient=gws-wiz-serp");

		List<WebElement> cases = driver
				.findElements(By.xpath(".//*[local-name()='svg' and @class='uch-psvg']//*[name()='rect']"));

		Actions action = new Actions(driver);
		for (WebElement c : cases) {

			action.moveToElement(c).perform();
			System.out.println(driver.findElement(By.xpath(".//*[@class='ExnoTd']")).getText());
		}

	}

}
