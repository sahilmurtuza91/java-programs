package loopControlInstruction;
import java.util.Scanner;
public class forLoop {
public static void main(String[] args) {
	System.out.println("Going to print the first n odd number using the for loop");
	int a;
	Scanner s=new Scanner(System.in);
	System.out.print("Enter the number g=from where you want to print the odd number: ");
	a=s.nextInt();
	for(int i=0; i<=a; i++) {
		if(i%2!=0) {
			System.out.println(i);
		}
	}
}
}
