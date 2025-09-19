package conditionals;

import java.util.Scanner;

public class practiceSet {
	public static void main(String[] args) {
		System.out.println("-----Practice Questions-----");

		
		// Question 1
		
		System.out.println("Question 1. ");
		int a = 10;
		if (a == 11) {
			System.out.println("I am 11");
		} else {
			System.out.println("I am not 11");
		}
		System.out.println();
		
		// Question 2

		System.out.println(
				"Question 2 'To Check wheather a student is pass or fail in the exam.\nThe codition to pass in the exam is to score minimum 33% in each subject and 405 in total subject");
		Scanner s = new Scanner(System.in);
		System.out.println("Entre the marks of three subject");
		int sub1 = s.nextInt();
		int sub2 = s.nextInt();
		int sub3 = s.nextInt();
		int total = sub1 + sub2 + sub3;
		float totalpercentage = (total / 300f) * 100;
		if (sub1 >= 33 && sub2 >= 33 && sub3 >= 33 && totalpercentage >= 40) {
			System.out.println("You pass the exam, Conguratulation");
			System.out.println("Your total Score is " + totalpercentage + "%");
		} else {
			System.out.println("You fail the exam, try again");
			System.out.println("Your total Score is " + totalpercentage + "%");
		}
		System.out.println();

		
		//Question 3
		
		System.out.println("Question 3. 	Calculate the Income tax paid by an Employee");
		System.out.println("Enter your annual Income...");
		long income = s.nextLong();
		if (income < 250000) {
			System.out.println("You should not need to pay any tye pf taxes because your annula income is " + income);
		} else if (income > 250000 && income <= 500000) {
			double taxes = (income * 5) / 100f;
			System.out.println("You have to pay the tax " + taxes + " And your total annual income is " + income);
		} else if (income > 500000 && income <= 1000000) {
			double taxes = (income * 20) / 100f;
			System.out.println("You have to pay the tax " + taxes + " And your total annual income is " + income);
		} else if (income > 1000000) {
			double taxes = (income * 30) / 100f;
			System.out.println("You have to pay the tax " + taxes + " And your total annual income is " + income);
		} else {
			System.out.println("Please Enter a valid income...");
		}
		System.out.println();

		
		//Question 4
		
		System.out.println("Question 4.  Check which type of website are these which is given bu=y the user.");
		System.out.print("Please Enter a Valid Website.");
		String Website = s.nextLine();
		if (Website.endsWith(".com")) {
			System.out.println("This Website is Commercial Website.");
		} else if (Website.endsWith(".org")) {
			System.out.println("This is Orgination Website.");
		} else if (Website.endsWith(".in")) {
			System.out.println("This website is Indian Website.");
		} else {
			System.out.println("Please entre a valid Website");
		}
		s.close();
	}
}
