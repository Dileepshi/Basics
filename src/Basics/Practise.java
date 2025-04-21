package Basics;

public class Practise {

	public static void main(String[] args) {
		
		StringBuilder bb = new StringBuilder();
		//System.out.println(Math.random()*10);
		String chars = "abcddefghijklmnopqrstuvwxyz";
		
		for(int i=0;i<10;i++) {
			
			 int y = (int) (Math.random()*10);
			char cc = chars.charAt(y);
			bb.append(cc);
			
		}
		
		System.out.println(bb);

	}

}
