package Java.Basics.Naveen;

public class FibonacciSeries {

	public static void main(String[] args) {

		int t1 = 0;
		int t2 = 1;
		int num=20;

		for (int i = 0; i < num; i++) {

			System.out.println(t1);
			int sum = t1 + t2;

			t1 = t2;
			t2 = sum;
			

		}

	}

}
