package baseclass;

public class Practise {

	public static void main(String[] args) {

		int num =19 ; 
		
		boolean status = true;
		
		for (int i =2 ; i <num ; i++ ) {
			
			if ( num % i ==0 ) {
				
				status = false;
			}
		}
		
		System.out.println(status);
	
	}
	
}
