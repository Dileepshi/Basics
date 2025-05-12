package baseclass;

public class pra {

	public static void main(String[] args) {

		pra.test1();

	}

	public static void pal() {

		String testCaseName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		System.out.println(testCaseName);

	}

	public static void test1() {

		int num = 151;
		int r;
		int reverse = 0;
		while (num > 0) {

			r = num % 10;

			reverse = (reverse*10) + r;

			num = num / 10;

		}
		System.out.println(reverse);

	}

}
