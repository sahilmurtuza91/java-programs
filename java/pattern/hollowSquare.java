package pattern;

import java.util.Scanner;

public class hollowSquare {
	public static void main(String[] args) {
		System.out.println("Hollow Square pattern");
		System.out.println("Enter the size of the hollow square.");
		Scanner s = new Scanner(System.in);
		int size = s.nextInt();
		for (int i = 1; i <= size; i++) {
			for (int j = 1; j <= size; j++) {

				if (i == 1 || i == size || j == 1 || j == size) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		s.close();

	}
}
