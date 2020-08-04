package baseclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Parent  {
	
WebDriver driver;
	
	@BeforeTest // or 
	//@BeforeClass //  will run only once for all the @Tests in child
	public void setup(){
		
		System.setProperty("webdriver.chrome.driver", "D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver81.exe");
	    driver=new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://seleniumpractise.blogspot.com/2016/11/handle-bootstrap-model-dialog-in.html");
        Reporter.log("---- Browser Started -----",true);
        
	}
	@AfterTest
	//@AfterClass //  will run only once for all the @Tests in child
	public  void logoff() {
	        driver.quit();
			 Reporter.log("---- Browser Ends -----",true);
			}

}
