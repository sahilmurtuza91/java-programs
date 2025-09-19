package collection_framework;

import java.util.GregorianCalendar;
import java.util.TimeZone;

public class GreogorianCalendar_uses {
	public static void main(String[] args) {
		GregorianCalendar g1=new  GregorianCalendar();
		System.out.println(g1.isLeapYear(2020));
		String[] a=TimeZone.getAvailableIDs();
		for(String i:a) {
			System.out.println(i);
		}
		System.out.println(TimeZone.getDefault());
	}
}
