package Java.Basics.Naveen;

public class Binary_to_decimal_conversion {

	public static void main(String[] args) {
		
		long num =101011;
		int deciaml = Binary_to_decimal_conversion.binarytodecimal(num);
		System.out.println(deciaml);
	}	
	
	public static int binarytodecimal(long num) {
		
		int decimalNumber = 0;
		long remainder;
		
		int i=0;
		
		if(num!=0) {
			
			remainder=num%10;
			num=num/10;
			
			decimalNumber +=remainder * Math.pow(2, i);
			
			i++;
			
		}
		
		return decimalNumber;
		
	}

}
