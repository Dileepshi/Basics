package Basics;
import java.text.ParseException;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Numbers {

	public static void main(String[] args) throws ParseException {

		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver83.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		Set<Cookie>cookies=driver.manage().getCookies();
		
		for (Cookie a : cookies) {
			
			String cookiename = a.getName();
			System.out.println(cookiename);
		}
	}

}
