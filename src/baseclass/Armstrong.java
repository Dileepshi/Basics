package baseclass;

public class Armstrong {

	public static void main(String[] args) {
		
		//ex: 153;
        // 1*1*1 = 1
		// 5*5*5= 125
		// 3*3*3 = 27
		// 1 +125+27 = 153
		
		Armstrong.pal(153);
	
	}
	
public static void pal(int num) {
		
		int r=0;
		int finalNumber = 0;
		int initialNumber ;
		
		initialNumber=num;
		
		while(num>0) {
			
			r= num % 10 ;
			
			num=num/10;
			finalNumber= finalNumber+(r*r*r);
		}
		
		if(initialNumber==finalNumber) {
			
			System.out.println("This is Armstrongnumber");
		}
		else 
		{
			System.out.println("This is not a Armstrongnumber");
		}

	}

}
