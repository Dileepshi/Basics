package Basics;

import org.apache.commons.lang3.RandomStringUtils;

public class random_strings {
	
	public static void main(String[] args) {
		
		random_strings n = new random_strings();
		String St=n.randomstring();
		int num=Integer.parseInt(n.randomnumber());
		
		System.out.println(St);
		System.out.println(num);
		
	}
	
	
	public String randomstring() {
		String randomString = RandomStringUtils.randomAlphabetic(5);
		return randomString;

	}
	
	public String randomnumber() {
		String randomNumber = RandomStringUtils.randomNumeric(2);
		return randomNumber;

	}
	

}
