package dataType;
import java.util.Scanner;
public class check_integer {
public static void main(String[] args) {
	System.out.println("We are now performing to check wheather a given user values is integer or not:");
	Scanner s=new Scanner(System.in);
	System.out.println("Entre something...");
	if(s.hasNextInt()) {
		int a=s.nextInt();
		System.out.println("Yes the given input by the user is integer and that is "+a);
	}
	else {
		System.out.println("The given input is not a integer");
	}
	
}
}
