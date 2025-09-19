package Exception_handling;
import java.util.Scanner;
public class try_cathch {
public static void main(String[] args) {
	System.out.println("Performinf the try and cathch block statemnet");
	int a=10;
	int b;
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the nummmber for division: ");
	b=s.nextInt();
	try {
		System.out.println("The output after dividing the number is "+a/b);
	}
	catch (Exception e) {
		System.out.println("Not performing the division because of 'b'= "+b);
		System.out.println(e);
	}
	
}
}
