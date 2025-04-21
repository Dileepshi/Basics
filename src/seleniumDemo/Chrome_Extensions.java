package seleniumDemo;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

public class Chrome_Extensions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
				"D:\\Automation\\Drivers\\chromedriver_win32\\chromedriver85.exe");
		
		// got to extensions in chrome settings -->click developer mode , here u can see all the ids of extensions
		//C:\Users\dileep.ks\AppData\Local\Google\Chrome\User Data\Default\Extensions\
		// go to the above path to see all the extension details locally
		// in chrome settings click pack extensions and add the path of any id till root and save
		// .crx wil be created in the path of the extension id
		// use tat path in chrome add extentions method to access that extension when automated
		ChromeOptions options = new ChromeOptions();
		options.addExtensions(new File("C:\\Users\\dileep.ks\\AppData\\Local\\Google\\Chrome\\User Data\\Default\\Extensions\\hegbjcdehgihjohghnmdpebepnoalode\\1.2.47_0.crx"));
		// Desired capabilities
		//The desired capability is a series of key/value pairs that stores the browser properties like browsername, browser version, the path of the browser driver in the system
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability(CapabilityType.ACCEPT_SSL_CERTS,true);
		capabilities.setCapability(CapabilityType.TAKES_SCREENSHOT,true);
		capabilities.setCapability(CapabilityType.BROWSER_NAME,"IE");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
}
