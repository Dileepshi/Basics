package seleniumdemo6;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

////////////////Listener at class level///////////////////////
//@Listeners(seleniumdemo6.TestngListener.class)
///////////////Listener at Suite level will be done in XML file.. please check XML name ;  testnglistener////
public class ListenerCase {

	@Test
	public void Case() {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://seleniumpractise.blogspot.com/2016/08/bootstrap-dropdown-example-for-selenium.html");
		System.out.println(driver.getTitle());
	}

	@Test
	public void Case1() {

		System.out.println("Test Case 2 ");
		Assert.assertTrue(false);

	}

}
