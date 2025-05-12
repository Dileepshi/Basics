package Question_Answers;

import org.openqa.selenium.firefox.FirefoxDriver;

public class QandA2 {
	
	FirefoxDriver driver = new FirefoxDriver();
	
	
	
	// 1. which HTML attribute should be unique
	// A. id should be unique
	
	//2. why cant we write 	RemoteWebDriver	driver = new FirefoxDriver();
	//WebDriver (interface)
    //       ↑
    // RemoteWebDriver (class)
    //       ↑
    //FirefoxDriver (class)
	// A. Webdriver is an interface , Remotewebdriver implements Webdriver means it uses all the methods of webdriver.
	//    Chromedriver, Firefoxdriver implements Remotewebdriver. But we usually use Webdriver driver = new FirefoxDriver();,
	//    which means child class Firefoxdriver object is created with the reference of Grandparent class.
	//   you also can use Remotewebdriver as a ref to Chromedriver or Firefoxdriver

    // 3. why do we use chromedriver/geckodriver exe files
    // A . these files will act as a selenium stand alone server which will help interact with the browser , creates session id 
	 // and act upon the session id
	
	
	

}
