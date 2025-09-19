package Exception_handling;
import java.util.InputMismatchException;
import java.util.Scanner;
public class specificException2 {
public static void main(String[] args) {
	int [] arr= {1,2,3,4};
	int n,p;
	Scanner sc =new Scanner(System.in);
	try {
		System.out.println("Enter the arry index number: ");
		n=sc.nextInt();
		System.out.println("The value of the arr at index "+n+" is "+arr[n]);
		System.out.println("Enter the number: ");
		p=sc.nextInt();
		System.out.println("The division of the arry with the number "+p+" is "+arr[n]/p);
	}
	catch(ArithmeticException e) {
		System.out.println("Arithematic Exception occure: "+e);
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("The size of the array is out of the limit: "+e);
	}
	catch(InputMismatchException e) {
		System.out.println("The input is only acceptable in the integer form: "+e);
	}
	catch(Exception e) {
		System.out.println("Other error: "+e);
	}
	
}
}
