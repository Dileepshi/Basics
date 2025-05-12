package Basics;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class AdvancedIF_Exception {

	static int maxCount = 15;

	
	public static void clean(int i) {

		if (maxCount > i && i > 0) {

			System.out.println("works");
		} else {

			throw new SkipException("wrong value");

		}

	}
	@Test
	public void run() {
		AdvancedIF_Exception.clean(20);
		
		
		
	}

}
