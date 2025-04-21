package seleniumdemo7;

import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;

public class CaptureImage {

	public static void main(String[] args) throws IOException {
		
		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		WebElement googleImage=driver.findElement(By.xpath("/html/body/div[1]/div[2]/div/img"));
		
		Screenshot googlescreenshot = new AShot().takeScreenshot(driver,googleImage);
		ImageIO.write(googlescreenshot.getImage(),"png",new File("D:\\Automation\\screenshots\\googlepage.png"));

	}

}
