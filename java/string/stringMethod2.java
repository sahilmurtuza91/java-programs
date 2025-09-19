package string;
import java.util.Scanner;
public class stringMethod2 {
public static void main(String[] args) {
	System.out.println("Here we procced the string method: ");
	System.out.println();
	System.out.println("Here we going to perform the replace the charactre to other chharacter: ");
	Scanner s=new Scanner(System.in);
//	System.out.println("Enter something");
	String input="sahil Murtuza";
	System.out.println("The original input is '"+input+"' and aftre replace the character the string is '"+input.replace('s', 'k'));
	System.out.println("check wheather a string is start with the given character or not");
	System.out.println(input.startsWith("s"));
	System.out.println(input.endsWith("za"));
	System.out.println(input.charAt(3));
	System.out.println(input.indexOf("a"));
	System.out.println(input.lastIndexOf("a"));		//his returns the last occurrence of "a" in the entire string from right to left.
	System.out.println(input.lastIndexOf("a",2));	//This does the same search, but only up to index 2.
	System.out.println(input.equals("SAHIL MURTUZA"));
	System.out.println(input.equalsIgnoreCase("SAHIL MURTUZA"));
}
}
