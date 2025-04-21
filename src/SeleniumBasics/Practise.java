package SeleniumBasics;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Practise {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\New\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		
		JavascriptExecutor js =(JavascriptExecutor)driver; 
		String height =js.executeScript("return document.body.scrollHeight").toString();
		System.out.println(height);
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight);");

	}

}
