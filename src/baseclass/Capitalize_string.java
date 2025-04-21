package baseclass;

public class Capitalize_string {

	public static void main(String[] args) {
		
		String dileep = "naveen Automation Labs";
		String complete = "";
		
		String[] words = dileep.split("\\s");
		
		for(String a : words) {
		String Firstletter = a.substring(0,1).toUpperCase();
		String lastletter = a.substring(1);
		 complete=complete+Firstletter+lastletter+ " ";
		}
		System.out.println(complete);
		
		String d= "dileep";
		
//		String aa = null;
//		for(int i=0; i<d.length();i++) {
//			
//			 aa=d.toUpperCase();
//			
//		}
		String dd=d.toUpperCase();
		System.out.println(dd);
	
		

	}

}
