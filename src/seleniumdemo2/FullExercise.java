package seleniumdemo2;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FullExercise {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		// Is displayed is used when particular object is in code base but it is
		// in visible mode or not

		driver.get("http://www.makemytrip.com/");
		driver.manage().window().maximize();

		driver.findElement(By.xpath(".//*[text()='DEPARTURE']")).click();
		Thread.sleep(2000);

		while (!driver.findElement(By.xpath(".//div[@class='DayPicker-Month']/div/div[contains(text(),'202')]"))
				.getText().contains("September 2021")) {

			driver.findElement(By.xpath(".//*[@aria-label='Next Month']")).click();

		}

	}
}
