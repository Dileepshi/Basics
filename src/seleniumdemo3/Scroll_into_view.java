package seleniumdemo3;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Scroll_into_view {

	@Test
	public void scrollpage() throws Throwable {
		// javascript executor is an interface helps to run java script in selenium

		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver83.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://manos.malihu.gr/repository/custom-scrollbar/demo/examples/complete_examples.html");

		JavascriptExecutor je = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath("//*[@id='mCSB_9_container']/ul/li[1]/h2"));
		je.executeScript("arguments[0].scrollIntoView(true);", element); // arguments[0]  refers to the first parameter passed to the script — here, it’s the element
		System.out.println("Text is " + element.getText());

	}
}