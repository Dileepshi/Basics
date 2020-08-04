package baseclass;
import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class child1 extends Parent {
	
	
   @Test(description="This case is for valid crendentails")
	public  void ch1() {
	  
			 Reporter.log("----Login -----",true);
			}
   
   @Test(description="This case is for invalid crendentails")
	public  void ch2() {
	        
			 Reporter.log("----Login -----",true);
			}
	

}
