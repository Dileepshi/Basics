package Basics;

public class random_strings2 {

	public static void main(String[] args) {

		System.out.println("started");

		StringBuilder sb = new StringBuilder();
		String characters = "abcdefdfghjcvbjncvgbhjn";
		for (int i = 0; i < 10; i++) {
			int index = (int) (Math.random() * 10);
		
			sb.append(characters.charAt(index));

		}
		System.out.println(sb);
	}
}
