package methodsJava;
import java.util.Scanner;
public class PracticeQuestion {
	int table(int x) {
		System.out.println("printing the table: ");
		for(int i=0; i<=10; i++) {
			System.out.println(x+" x "+i+" = "+(i*x));
		}
		return 0;
	}
	void pattern(int y) {
		for(int i=0; i<y; i++) {
			for(int j=0; j<=i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	int sum(int z) {
		if(z==1) {
			return 1;
		}
		else {
			return z+sum(z-1);
		}
	}
	void invertedTriangle(int p) {
		for(int i=p; i>0; i--) {
			for(int j=i; j>0; j--) {
				System.out.print("*");
			}
			System.out.println();
		}
	
	}
public static void main(String[] args) {
	System.out.println("Performing the Practice question");
	Scanner s=new Scanner(System.in);
	PracticeQuestion obj= new PracticeQuestion();
	// Question 1
	System.out.println("Question 1 ");
	System.out.println("Enter teh number to print the table: ");
	int a=s.nextInt();
	obj.table(a);
	
	// Question 2
	System.out.println();
	System.out.println("Question 2");
	System.out.println("Enter the size of the triangele pattern: ");
	int b=s.nextInt();
	obj.pattern(b);
	
	// Question 3
	System.out.println();
	System.out.println("Question 3");
	System.out.println("Enter the number to calculate their first natural number: ");
	int c=s.nextInt();
	System.out.println("Sum of the first "+c+" number is "+obj.sum(c));
	
	//Question 4
	System.out.println();
	System.out.println("Question 4");
	System.out.println("Enter the size of the triangele pattern: ");
	int d=s.nextInt();
	obj.invertedTriangle(d);
	

	
}
}
