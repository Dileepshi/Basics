package seleniumdemo5;

import java.util.ArrayList;
import org.testng.TestNG;

public class Runner {

	public static void main(String[] args) {
		// this program helps to run the failed test cases
		// this is a class which can be used to run tests from code instead of
		// testng.xml
		
		ArrayList<String> ll = new ArrayList<String>();
		ll.add("C:\\Users\\dileep.ks\\workspace\\Basics\\test-output\\SampleSuite\\testng-failed.xml");
		
		TestNG failedCases = new TestNG();
		failedCases.setTestSuites(ll);
		failedCases.run();
	}

}
