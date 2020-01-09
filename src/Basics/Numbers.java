package Basics;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Numbers {

	public static void main(String[] args) throws ParseException {

		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		Set<Cookie>cookies=driver.manage().getCookies();
		
		for (Cookie a : cookies) {
			
			String cookiename = a.getName();
			System.out.println(cookiename);
		}
	}

}
