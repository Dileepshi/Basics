package Java.Basics2.Naveen;

public class DivideByZero {

	public static void main(String[] args) {
		

		
		System.out.println(9.9/0);
		System.out.println(9/0.0);
		System.out.println(9.999f/0.0);
		System.out.println(9.999d/0.0);
		
		// all the above cases will give Infinity instead of arithemetic execption
		// this wil give java.lang.ArithmeticException:
		// 	System.out.println(9/0);
		
		System.out.println(0.0/0.0);//NAN

	}

}
