package oops_java;
import java.util.Scanner;
class square{
	int x =0;
	Scanner s=new Scanner(System.in);
	void initilize() {
		System.out.println("Enter the side of the square");
		x=s.nextInt();
	}
	void area() {
		System.out.println("The area of the square is "+(x*x));
	}
	void perimeter() {
		System.out.println("The perimeter of the square is "+(4*x));
	}
	
}
public class PracticeSet {
public static void main(String[] args) {
	System.out.println("Question 1");
	square square1=new square();
	square1.initilize();
	square1.area();
	square1.perimeter();
	
	
}
}
