package baseclass;

import com.sun.org.apache.xml.internal.security.exceptions.Base64DecodingException;
import com.sun.org.apache.xml.internal.security.utils.Base64;

public class Endode_and_decode {

	public static void main(String[] args) throws Base64DecodingException {
		
		String ll = "aGVs";

		String sss = Base64.encode(ll.getBytes());
		
		System.out.println(new String(sss));
		
		byte[] ss = Base64.decode(ll.getBytes());
		
		
	   System.out.println(new String(ss));
	   
		
		

	}

}
