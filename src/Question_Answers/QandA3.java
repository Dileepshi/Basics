package Question_Answers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class QandA3 {

	public static void main(String[] args) throws ParseException {

		String dat= "10-12-2024";
		Date d= new Date();
		System.out.println(d.toString());
		SimpleDateFormat ff = new SimpleDateFormat("dd-MM-yyyy");
		
		
        long bb=TimeUnit.MILLISECONDS.toDays(d.getTime()-ff.parse(dat).getTime());
		
        System.out.println(bb);
		
		
	}

}
