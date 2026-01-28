package baseclass;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.openqa.selenium.support.ui.Select;

public class AA {

	public static void main (String[] args) throws ParseException{
		String nextDate = "";
		Calendar today = Calendar.getInstance();
		DateFormat format = new SimpleDateFormat("yyyy/MM/dd");
		today.add(Calendar.DAY_OF_YEAR, 1);
		
		nextDate = format.format(today.getTime());
        String Month=nextDate.split("/")[1];
        String thismonth =null;
        if(Integer.valueOf(Month) < 10) {
        	
        	thismonth=Month.substring(1);
        }
        //Month.toString();
        String date=nextDate.split("/")[2];
        System.out.println(date);
        System.out.println(thismonth);
	}
}
