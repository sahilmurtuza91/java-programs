package dataType;
import java.util.Scanner;
public class userInput {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number just to check that that the user input");
		int a=s.nextInt();
		System.out.println("The input given by the user is "+a);
		System.out.println("Now we are going to take the user input to add the three number:");
		System.out.println("Enter the first number:");
		int x=s.nextInt();
		System.out.println("Entre the second number:");
		int y=s.nextInt();
		System.out.println("Enter the third number:");
		int z=s.nextInt();
		System.out.println("The sum of the three number is "+(x+y+z));
		s.close();
				}

}
