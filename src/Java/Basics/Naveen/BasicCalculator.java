package Java.Basics.Naveen;

import java.util.Scanner;

public class BasicCalculator {

	public static void main(String[] args) {

		Scanner reader = new Scanner(System.in);
		System.out.println("Enter the number");
		double firstNumber = reader.nextDouble();
		double secondnumber = reader.nextDouble();
		System.out.println("Enter the operator");
		char operator = reader.next().charAt(0);

		double result = 0;
		switch (operator) {
		

		case '+':

			result = firstNumber + secondnumber;
			break;

		case '-':

			result = firstNumber - secondnumber;
			break;

		case '/':

			result = firstNumber / secondnumber;
			break;

		default:
			System.out.println("Enter the valid number");
			break;
		}
		
		System.out.println(result);

	}

}
