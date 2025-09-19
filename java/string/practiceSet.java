package string;
import java.util.Scanner;
public class practiceSet {
public static void main(String[] args) {
	System.out.println("Practice set:");
	Scanner s=new Scanner(System.in);
	System.out.println();
	System.out.println("Question 1");
	System.out.println("Enter your name to make it lowercase:");
	String name=s.nextLine();
	System.out.println(name.toLowerCase());
	System.out.println();
	System.out.println("Question 2 to replace the space with underscore(_):");
	System.out.println(name.replace(" ", "_"));
	System.out.println();
	System.out.println("Question 3 to replace the name to same real name in the letter:");
	String letter="Dear name, thanks alot!";
	System.out.println(letter.replace("name", "sahil"));
	System.out.println();
	System.out.println("Question 4 to detect double and triple space:");
	String sentece="my name is sahil  murtuza   and how are you     what are you doing  currently right now!";
	System.out.println(sentece.replace("  ", "--"));
}
}
