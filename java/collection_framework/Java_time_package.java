package collection_framework;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Java_time_package {
public static void main(String[] args) {
	LocalDate ld=LocalDate.now();
	System.out.println(ld);
	
	LocalTime lt=LocalTime.now();
	System.out.println(lt);
	
	LocalDateTime ldt=LocalDateTime.now();
	System.out.println(ldt);
	
	DateTimeFormatter dtf=DateTimeFormatter.ofPattern("MM-yyyy-dd HH:mm:ss");
	String mydate=ldt.format(dtf);
	System.out.println(mydate);
}
}
