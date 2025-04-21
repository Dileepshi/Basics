package Basics;

public class Basic {

	public static void main(String[] args) {
		String a = "10.470,00";// 10,470.00
		a = a.replace(".", "").replace(",00", "");
		System.out.println(a);

		String data = "abcdef";
		String dataremovingsubstrings = data.substring(3,5);
		String dataremovingsubstrings1 = data.substring(1,data.length()-1);
		System.out.println(dataremovingsubstrings);
		System.out.println(dataremovingsubstrings1);
//new added again1
	}

}
