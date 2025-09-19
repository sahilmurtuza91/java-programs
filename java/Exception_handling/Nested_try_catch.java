package Exception_handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Nested_try_catch {
public static void main(String[] args) {
	System.out.println("Here performing the nested try");
	
		int [] arr= {1,2,3,4};
		int n,p;
		Scanner sc =new Scanner(System.in);
		boolean flag=true;
		while(flag) {
			try {
				try {
					System.out.println("Enter the arry index number: ");
					n=sc.nextInt();
					System.out.println("The value of the arr at index "+n+" is "+arr[n]);
					System.out.println("Enter the number: ");
					p=sc.nextInt();
					System.out.println("The division of the arry with the number "+p+" is "+arr[n]/p);
					flag=false;
				}
				catch(ArithmeticException e) {
					System.out.println("Arithematic Exception occure: "+e);
					System.out.println("This is level 2 catch");
					sc.nextLine();
					
				}
				catch(ArrayIndexOutOfBoundsException e) {
					System.out.println("The size of the array is out of the limit: "+e);
					System.out.println("This is level 2 catch");
					sc.nextLine();
				}
				catch(InputMismatchException e) {
					System.out.println("The input is only acceptable in the integer form: "+e);
					System.out.println("This is level 2 catch");
					sc.nextLine();
				}
				catch(Exception e) {
					System.out.println("Other error: "+e);
					System.out.println("This is level 2 catch");
					sc.nextLine();
				}

			}
			catch (Exception e){
				System.out.println("This is level 2 catch");
				sc.nextLine();
			}
		}
}
}
