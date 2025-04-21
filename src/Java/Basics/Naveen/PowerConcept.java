package Java.Basics.Naveen;

public class PowerConcept {

	public static void main(String[] args) {
		//double output = Math.pow(2, 23);
		
		//or
		
		int base=2;
		int exponent=4;
		long result = 1;
		while(exponent!=0) {
			result*=base;
			
			exponent--;
		}
		
		System.out.println(result);

	}

}
