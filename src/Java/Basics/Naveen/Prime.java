package Java.Basics.Naveen;

public class Prime {

	public static void main(String[] args) {

		int num = 49;
		boolean flag = true;

		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				flag = false;
			}

		}
		if (flag) {
			System.out.println("Prime");

		} else {
			System.out.println("not Prime");
		}
	}

}
