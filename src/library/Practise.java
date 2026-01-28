package library;

import java.util.HashMap;

import org.testng.annotations.Test;

public class Practise {
	
	
	public static HashMap<String, String> user (){
		
		HashMap<String , String> userss= new HashMap<String , String>();
		userss.put("a", "Dils_thri");
		
		return userss;
	}
	
	@Test
	public void play() {
		
		String[] aa = Practise.user().get("a").split("_");
		

		System.out.println(aa[1]);
		
		
	}
	
	
	


}
