package Basics;

public class Basic {

	public static void main(String[] args) {
		String a = "10.470,00";// 10,470.00
		a = a.replace(".", "").replace(",00", "");
		System.out.println(a);

		String data = "abcdef";
		String dataremovingsubstrings = data.substring(1, 2);
		System.out.println(dataremovingsubstrings);
//new added again1
	}

}
