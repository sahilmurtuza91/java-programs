package string;

import java.util.Scanner;

public class first {
	public static void main(String[] args) {
		System.out.println("Now we are going to check wheathre a given input by the user is string or not:");
		Scanner s = new Scanner(System.in);
		System.out.print("Enter something to check wheather it is string or not: ");
		String input = s.nextLine();
		if (input.matches(".*\\d.*")) {
			System.out.println(
					"The given input is not a pure string it may contain some numeric values or symbols and thst is "
							+ input);
		} else {
			System.out.println("Yes, the given input is pure string and that is " + input);
		}
		s.close();
	}
}
