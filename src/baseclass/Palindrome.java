package baseclass;

public class Palindrome {

	public static void main(String[] args) {
		
		Palindrome.pal(151);
		
		
	}
	
	public static void pal(int num) {
		
		int rev=0;
	    int actualnum = num;
		
		while(num>0) {	
			
			int n= num % 10 ;
			
			rev =(rev*10)+n;
			num= num /10;  
		}
		
		if(actualnum==rev) {
			
			System.out.println("This is palindrome");
		}
		else 
		{
			System.out.println("This is not a palindrome");
		}

	}

}
