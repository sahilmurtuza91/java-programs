package dataType;
import java.util.Scanner;

public class userinputstring {
public static void main(String[] args) {
	System.out.println("Now we are proving a concept to  take the user string and make it gread because user gives their name instead of any string");
	Scanner s= new Scanner(System.in);
	System.out.println("Enter your name:");
//	String name=s.next();     // It will only read the one word until the white space is not occure or new line
//	System.out.println("Good Morning "+name);
//	System.out.println("Thanks visit Again!");
	String fullname=s.nextLine();     //  it will read whole the sentences until a newline character (\n) is not encountered
	System.out.println("Good Morning "+fullname);
	s.close();
}
}
