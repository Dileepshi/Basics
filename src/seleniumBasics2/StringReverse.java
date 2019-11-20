package seleniumBasics2;

public class StringReverse {
	
	public static void main(String[] args) {

		String name = "my name is Dileep";
		
		String[] splitstring= name.split("");
		
		int lengthOfString=splitstring.length;
		
		for (int i=lengthOfString-1;i>=0; i--) {
			
			System.out.print(splitstring[i]);
			
		}
		
				
	}

}
