package Basics;

import java.util.ArrayList;
import java.util.Iterator;

public class HasNext {

	public static void main(String[] args) {

		String[] data = { "a", "b", "c" };

		ArrayList<String> arrayData = new ArrayList<>();
		for (String a : data) {

			arrayData.add(a);

		}
		Iterator<String> ite = arrayData.iterator();

		while (ite.hasNext()) {

			System.out.println(ite.next());
		}

	}

}
