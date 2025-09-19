package string;

import java.util.Scanner;

public class stringMethod {
	public static void main(String[] args) {
		System.out.println("Now we are going to perform the following string methods: ");
		Scanner s = new Scanner(System.in);
		System.out.print("Enter something to perform some operation: ");
		String input = s.nextLine();
		System.out.println("Now we are going to find the length of the string: " + input.length());
		System.out.println();
		System.out.print("Ente somethg to make it in lowercase: ");
		String input2 = s.nextLine();
		System.out.println("The lowercase of the user input is " + input.toLowerCase());
		System.out.println();
		System.out.print("Enter something to make it in upper case: ");
		String input3 = s.nextLine();
		System.out.println("The uppercase of the user input is " + input3.toUpperCase());
		System.out.println();
		System.out.print("Enter somethig to make it space free means it removes all the spaces: ");
		String input4 = s.nextLine();
		System.out.println("After trime the input of the user it will become " + input4.trim());
		System.out.println();
		System.out.print(
				"Enter somethig to print the sub string using its index but this will work as only printing the string from where the giving the start index: ");
		String input5 = s.nextLine();
		System.out.println("The substring using only the start index is '" + input5.substring(3)
				+ "', This will print the string from its third index and the original String is '" + input5 + "'");
		System.out.println();
		System.out.println(
				"Now this will work as same as the upper code will work but this will print the substrig by using the start and end index: ");
		System.out.print("Entre something: ");
		String input6 = s.nextLine();
		System.out.println(
				"Here we are going to print the substrung using the start inde as well as end index and that index is '"
						+ input6.substring(4, 7) + "' and the original string is '" + input6
						+ "' and the index of the substring is start index is 4 and the end index is 7");
		System.out.println();

	}
}
