package Basics;

public class Exceptions {

	public static void main(String[] args) {
		
		try {
			int a=100/0;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		System.out.println("Next Step");
		

	}

}
