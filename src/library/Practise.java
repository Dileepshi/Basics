package library;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Practise {
	
	
	public static HashMap<String, String> users (){
		
		HashMap<String , String> userss= new HashMap<String , String>();
		userss.put("a", "Dils_thri");
		
		return userss;
	}
	
	@Test
	public void play() {
		
		String[] aa = Practise.users().get("a").split("_");
		

		System.out.println(aa[1]);
		
		
	}
	
	
	


}
