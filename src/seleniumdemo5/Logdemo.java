package seleniumdemo5;

import java.util.concurrent.TimeUnit;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Logdemo {

	public static void main(String[] args) {
		Logger log = Logger.getLogger("Logdemo");
		PropertyConfigurator.configure("Log4j.properties");
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		log.info("Browser Opened");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		log.info("Browser Maximise");
		driver.get("http://seleniumpractise.blogspot.com/2016/08/bootstrap-dropdown-example-for-selenium.html");
		log.info("Application Launched");
		driver.findElement(By.xpath(".//*[@id='menu1']")).click();
		log.info("Click on button");
	}

}
