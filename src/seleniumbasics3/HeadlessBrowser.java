package seleniumbasics3;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.htmlunit.HtmlUnitDriver;

public class HeadlessBrowser {
	/*
	 * HtmlUnitDriver was a part of Selenium main distribution package prior to
	 * Selenium version 2.53. If you are using Selenium 2.52 or earlier you don't
	 * need to download and install HtmlUnitDriver, it is already there.
	 * 
	 * According to Selenium evolution strategy drivers should be separated from
	 * Selenium, and a driver release cycle should be synchronized with the target
	 * browser release cycle instead of Selenium release cycle. So this happened to
	 * HtmlUnitDriver too. It's not a part of the main Selenium distribution since
	 * version 2.53
	 */
	public static void main(String[] args) throws InterruptedException {
		
		//WebDriver driver = new HtmlUnitDriver();
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.makemytrip.com/");
		WebElement source = driver.findElement(By.id("hp-widget__sfrom"));
		source.clear();
		source.sendKeys("MUM");
		
	}

}
