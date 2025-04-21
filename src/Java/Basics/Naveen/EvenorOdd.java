package Java.Basics.Naveen;

import java.util.Scanner;

public class EvenorOdd {

	public static void main(String[] args) {
		
		Scanner reader = new Scanner(System.in); // this class is used to write input in console
		
		System.out.println("Please enter number");
		
		int number = reader.nextInt();
		if(number % 2 ==0) {
			
			System.out.println("You entered a even number");
			
		}
		else
		{
			
			System.out.println("You entered a odd number");
		}

	}

}
