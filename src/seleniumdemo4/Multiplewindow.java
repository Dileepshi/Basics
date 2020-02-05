package seleniumdemo4;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Multiplewindow {
	
	// different ways of handling windows
	//1.use iterator and by while loop has next and next
	//2.by for loop

	@Test
	public void TestPopUp() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver79.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("http://naukri.com");

		// It will return the parent window name as a String
		String parent = driver.getWindowHandle();
		//driver.findElement(By.xpath(".//a[@href='http://www.google.com']")).click();
		Set<String> allwindows = driver.getWindowHandles();
		int Count = allwindows.size();
		System.out.println("Size of childs" + Count);

		for (String child : allwindows	) {
			if (!parent.equalsIgnoreCase(child)) {
				driver.switchTo().window(child);
				Thread.sleep(3000);
				driver.findElement(By.xpath(".//input[@name='q']")).sendKeys("Dileep");
				driver.close();
			}

		}
		driver.switchTo().window(parent);
	}
}
