package collection_framework;
import java.util.Calendar;
public class Calendre_class {
public static void main(String[] args) {
	Calendar c=Calendar.getInstance();
	System.out.println(c.getCalendarType());
	System.out.println(c.getTimeZone());
	System.out.println(c.getFirstDayOfWeek());
	System.out.println(c.getTime());
	System.out.println(c.getInstance());
	System.out.println(c.get(Calendar.DATE));
	System.out.println(c.get(Calendar.HOUR));
	System.out.println(c.get(Calendar.SECOND));
	System.out.println(c.get(Calendar.SEPTEMBER));
	System.out.println(c.get(Calendar.HOUR_OF_DAY));
	System.out.println("Here we are printing the time in the formate of railway");
	System.out.println(c.get(Calendar.HOUR_OF_DAY)+":"+c.get(Calendar.MINUTE)+":"+c.get(Calendar.SECOND));
}
}
