package Multidimentionalarray;
import java.util.Scanner;
public class twoDarray {
public static void main(String[] args) {
	System.out.println(":-----Here we are going to perform the two dimentional array:-----");
	Scanner s=new Scanner(System.in);
	// Initilization of 2-D Array
	int [][] number=new int[2][3]; // here the 2-D Array is created in the form of table in which there is two row and 3 column
	
	// Entering the value in 2-D array
	System.out.println("Entre the value in 2-D Array:");
	for(int i=0; i<2; i++) {
		for(int j=0; j<3; j++) {
			number[i][j]=s.nextInt();
			
		}
	}
	// Printing the 2-D Array value
	System.out.println();
	System.out.println("Printing the element of 2-D Array:");
	for(int i=0; i<2; i++) {
		for(int j=0; j<3; j++) {
			System.out.print(number[i][j]+"  ");
		}
		System.out.println();
	}
}
}
