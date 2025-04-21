package Java.Basics.Naveen;

public class Leap_year {

	public static void main(String[] args) {
		// divisble by 4
		// century years to be disible by 400

		boolean leap = false;
		int year = 2012;

		if (year % 4 == 0) {
			if (year % 100 == 0) {
				if (year % 400 == 0) {

					leap = true;
				} else {
					leap = false;
				}

			} else {
				leap = true;
			}

		} else {
			leap = false;
		}
		
		if (leap=true) {
			System.out.println("it is a leap year");
		}
		else
		{
			System.out.println("it is not a leap year");
		}

	}

}
