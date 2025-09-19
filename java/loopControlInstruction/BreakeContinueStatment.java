package loopControlInstruction;
import java.util.Scanner;
public class BreakeContinueStatment {
public static void main(String[] args) {
	System.out.println("Now we are going to use the Breaek and continue Statment");
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the  number upto which you want to print the number: ");
	int a=s.nextInt();
	System.out.println("Here we are going to use the Break Statement:");
	for(int i=1; i<a; i++) {
		if(i==7) {
			break;
		}
		System.out.println(i);
		
	}
	System.out.println();
	System.out.println("Here we are going to use the Continue Statement: ");
	for(int i=1; i<=a; i++) {
		if(i==7) {
			continue;
		}
		System.out.println(i);
		
	}
}
}
