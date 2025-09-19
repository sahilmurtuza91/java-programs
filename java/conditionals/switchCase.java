package conditionals;

import java.util.Scanner;

public class switchCase {
	public static void main(String[] args) {
		System.out.println("Here we are going to perform the calculator operation using the switch case:");
		System.out.println("-----Calculator-----");
		System.out.println("1.Addition\n2.Substraction\n3.Multiplication\n4.Division");
		System.out.println("Please Enter the input to perform operation given above:");
		System.out.print("Enter the first number: ");
		Scanner s = new Scanner(System.in);
		int first = s.nextInt();
		System.out.print("Enter the second number: ");
		int second = s.nextInt();
		System.out.println();
		System.out.println("Please entre your choice to perform arthematic operation...");
		int choice = s.nextInt();
		switch (choice) {
		case 1:
			System.out.println("The addition of the two number is " + (first + second));
			break;
		case 2:
			System.out.println("The subtraction between two number is " + (first - second));
			break;
		case 3:
			System.out.println("The multiplication of the two number is " + (first * second));
			break;
		case 4:
			System.out.println("The division of the two number is " + (first / second));
			break;
		default:
			System.out.println("Please Enter the valid choice!..");
		}
		s.close();
	}
}
