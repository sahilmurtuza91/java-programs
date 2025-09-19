package conditionals;

import java.util.Scanner;

public class if_else {
	public static void main(String[] args) {
		System.out.println(
				"Here we are going to use the if else conditon to check the studebt marks will comes in which grade!");
		Scanner s = new Scanner(System.in);
		System.out.println("Entre the Marks of the student:");
		int marks = s.nextInt();
		if (marks >= 90) {
			System.out.println("These student comes under the Grade 'A'");
		} else if (marks >= 70) {
			System.out.println("These student comes under the Grade of 'B'");

		} else if (marks >= 50 ) {
			System.out.println("These student comes under the Grade of 'C'");

		} else if (marks >= 30) {
			System.out.println("Thses student comes under the Grade of 'D'");
		} else {
			System.out.println(
					"Thses student comes under the grade of 'F' and these student ned to Reappeare in the upcoming exam to pass the exam!..");
		}
		s.close();

	}
}
