package Exception_handling;
import java.util.Scanner;
import java.util.InputMismatchException;
public class handlingSpecificException {
public static void main(String[] args) {
	System.out.println("Here we are performing the exception");
	int a=10;
	int b;
	Scanner s=new Scanner(System.in);
	try {
		System.out.println("Enter the value");
		b=s.nextInt();
		System.out.println("the value after division is "+a/b);
	}
	catch(ArithmeticException e) {
		System.out.println(e);
	}
	catch(InputMismatchException e) {
		System.out.println(e);
	}
	catch(Exception e) {
		System.out.println("Not performing the division");
		System.out.println(e);
	}
}
}
