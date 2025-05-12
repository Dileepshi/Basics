package baseclass;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ArrayConversion {

	public static void main(String[] args) {

		String[] names = { "a", "b", "c" };
		

		String combine = String.join("+", names);

		System.out.println(combine); // to combine strings

		// using streams

		String names1 = Arrays.asList("a", "b", "c").stream().collect(Collectors.joining(""));
		// if the values are integers
		//String names1 = Arrays.asList(1,2,3).stream().map(e -> String.valueOf(e)).collect(Collectors.joining(""));

		System.out.println(names1);

		// using StringBuilder
		
		System.out.println(ArrayConversion.builder(";","a","b","c"));

	}

	public static String builder(String seperator, String... values) {

		StringBuilder sb = new StringBuilder();

		for (String s : values) {

			if (s != null) {
				sb.append(s);
				sb.append(seperator);

			}

		}

		return sb.substring(0,sb.length()-1);

	}

}
