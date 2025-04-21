package seleniumdemo2;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Brokenlinks {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver79.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("http://www.google.co.in/");

		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Size of links" + links.size());
		links.addAll(driver.findElements(By.tagName("img")));
		System.out.println("Size of links and images" + links.size());

		System.out.println("Total links are " + links.size());

		for (int i = 0; i < links.size(); i++) {

			String googleurl = links.get(i).getAttribute("href");

			verifyLinkActive(googleurl);

		}

		/*  this below code wil help to parallel execution of all links 
		 * ArrayList<String> allLinks = new ArrayList<String>();
		 * 
		 * for (int i = 0; i < links.size(); i++) {
		 * 
		 * String link = links.get(i).getAttribute("href"); 
		 * allLinks.add(link); }
		 * 
		 * allLinks.stream().forEach(e -> verifyLinkActive(e) );
		 */
	}

	public static void verifyLinkActive(String linkUrl) {
		try {
			URL url = new URL(linkUrl);

			HttpURLConnection httpURLConnect = (HttpURLConnection) url.openConnection();

			httpURLConnect.setConnectTimeout(3000);

			httpURLConnect.connect();

			if (httpURLConnect.getResponseCode() == 200) {
				System.out.println(linkUrl + " - " + httpURLConnect.getResponseMessage());
			}
			if (httpURLConnect.getResponseCode() == HttpURLConnection.HTTP_NOT_FOUND) {
				System.out.println(linkUrl + " - " + httpURLConnect.getResponseMessage() + " - "
						+ HttpURLConnection.HTTP_NOT_FOUND);
			}
		} catch (Exception e) {

		}
	}

}
