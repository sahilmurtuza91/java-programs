package loopControlInstruction;
import java.util.Scanner;
public class PracticeSet {
public static void main(String[] args) {
	System.out.println("-----Practice Set-----");
	
	//Question 1.
	
	System.out.println("Question 1 upwardRightAngleTriangle Pattern printing");
	System.out.println("Entre the size of the triangle: ");
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	for(int i=0; i<a; i++) {
		for(int j=i; j<a; j++) {
			System.out.print("*"+" ");
		}
		System.out.println();
	}
	
	
	//Question 2.
	System.out.println("Question 2, Print the Multiplication Table:");
	System.out.print("Entre the number for which you want to print the table: ");
	int x=s.nextInt();
	int sum=0;
	for(int i=1; i<=10; i++) {
		System.out.println(x+" x "+i+" = "+(i*x));
		sum=sum+(i*x);
	}
	System.out.println("The sum of the number coming in the table "+x+" is "+sum);
}
}
