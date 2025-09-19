package arrayJava;
import java.util.Scanner;
public class forEachLoop {
public static void main(String[] args) {
	System.out.println(":-----Here we are going to perform another way to print the element of an arry by using the for each loop:-----");
	int [] marks=new int[5];
	System.out.println("Entre the five element inside the array");
	Scanner s=new Scanner(System.in);
	for(int i=0; i<5; i++) {
		marks[i]=s.nextInt();
	}
	System.out.println("Here We are going to print the element of an array");
	for(int x:marks) {   // This is called as for each loop.
		System.out.println(x);
	}
}
}
