package arrayJava;
import java.util.Scanner;
public class elementArrayReverseOrder {
public static void main(String[] args) {
	System.out.println("Here we are going to print the element of an array in the reverse order");
	Scanner s=new Scanner(System.in);
	System.out.println("Entre the size of an arry:");
	int x=s.nextInt();
	System.out.println("Entre the "+x+" element of an array ");
	int [] num=new int[x];
	for(int i=0; i<x; i++) {
		num[i]=s.nextInt();
	}
	System.out.println("Now we are going to print the element of an array in correct way");
	for(int i=0; i<x; i++) {
		System.out.print(num[i]+" ");
	}
	System.out.println();
	System.out.println("Now we are going to print the element of an array in reverse order:");
	for(int i=x-1; i>=0; i--) {
		System.out.print(num[i]+" ");
	}
	s.close();
}
}
