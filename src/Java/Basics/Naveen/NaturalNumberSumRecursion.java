package Java.Basics.Naveen;

public class NaturalNumberSumRecursion {

	public static void main(String[] args) {

		System.out.println(NaturalNumberSumRecursion.addNum(4));
	}

	public static int addNum(int num) {

		if (num != 0) {

			return num + addNum(num - 1);
		} else {
			return num;
		}
	}
}
