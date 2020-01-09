package seleniumDemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.internal.ProfilesIni;

public class FireFox_Profile {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver",
				"D:\\Automation\\Drivers\\geckodriver-v0.26.0-win64\\geckodriver.exe");
		
		ProfilesIni pi= new ProfilesIni();
		FirefoxProfile firefox_Profile = pi.getProfile("Automate");
		
		FirefoxOptions options = new FirefoxOptions();
		options.setProfile(firefox_Profile);
		
		WebDriver driver = new FirefoxDriver(options);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();

}

}