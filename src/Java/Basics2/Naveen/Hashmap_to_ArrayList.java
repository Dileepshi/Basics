package Java.Basics2.Naveen;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class Hashmap_to_ArrayList {

	public static void main(String[] args) {

		HashMap<String, Integer> maps = new HashMap<String, Integer>();
		maps.put("G", 1);
		maps.put("A", 1);
		maps.put("C", 1);
		maps.put("D", 1);

		Iterator it = maps.entrySet().iterator(); // this will give both key value
		Iterator<String> itss = maps.keySet().iterator();
		 
		 while (itss.hasNext()) {

				System.out.println(" 1 -- > " + itss.next());
			}


		while (it.hasNext()) {

			System.out.println(" 1.5 -- > " + it.next());
		}

		// convert hashmap Keys to arraylist

		ArrayList<String> arrays = new ArrayList<String>(maps.keySet());

		for (String t : arrays) {
			System.out.println(" 2 -- > " + t);
		}

		// convert hashmap Values to arraylist

		ArrayList<Integer> arrays1 = new ArrayList<Integer>(maps.values());

		for (Integer t : arrays1) {
			System.out.println(" 3 -- > " + t);
		}

	}

}
