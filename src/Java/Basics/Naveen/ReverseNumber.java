package Java.Basics.Naveen;

public class ReverseNumber {

	public static void main(String[] args) {
		
		int num=5987;
		int revString=0;
		StringBuilder rev=new StringBuilder(num).reverse();
		System.out.println("First" + rev.toString());
		
		while(num!=0) {
			
			int n =num % 10;
			revString = revString *10 + n;
			num = num/10;
			
		}
		System.out.println(revString);

	}

}
