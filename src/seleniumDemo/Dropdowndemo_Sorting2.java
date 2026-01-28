package seleniumDemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdowndemo_Sorting2 {
	//@Test
	public void selectvalues() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement daydrop = driver.findElement(By.id("month"));
		Select sel = new Select(daydrop);
		sel.selectByIndex(2);
		Thread.sleep(3000);
		sel.selectByValue("3");
		List<WebElement> month_list = sel.getOptions();
		// we can't take the list of webelements and put it in an String array like
		// below
		// you should take the strings of the webelements and add in the String array
		// List<WebElement> originallists = new ArrayList<>(month_list);
		List<String> originallists = new ArrayList<>();

		for (WebElement ele : month_list) {

			originallists.add(ele.getText());
		}

		System.out.println(" Sorting List is  " + originallists);

	}

	@Test
	public void arrays() {

		ArrayList<String> names = new ArrayList<String>(Arrays.asList("alex", "brian", "charles"));

		System.out.println(names.get(0));

		System.out.println(names.get(1));
	}
}