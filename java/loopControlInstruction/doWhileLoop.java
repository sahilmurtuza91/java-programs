package loopControlInstruction;
import java.util.Scanner;
public class doWhileLoop {
public static void main(String[] args) {
	System.out.println("We are going to perform the do while loop: ");
	System.out.println("This do perform any operation atleast once either its first condition not meet: ");
	int a;
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the number: ");
	a=s.nextInt();
	System.out.println("print the number from i upto "+a);
	
	do {
		System.out.println(a);
		a++;
	}while(a<5);
}
}
