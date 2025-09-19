package Multidimentionalarray;
import java.util.Scanner;
public class twoD_array_jagged_Array {
public static void main(String[] args) {
	System.out.println("Here we are going to perform the Jagged Array means row is fixed but the column size is not fixed");
	Scanner s=new Scanner(System.in);
	int x;
	System.out.print("Now please entre the sixe of Row: ");
	x=s.nextInt();
	int [][] num=new int[x][];
	System.out.println("Length of the Row is "+num.length);
	System.out.println("Now we are going to assing the column size for each row:");
	System.out.println("Entre the column size for each row");
	for(int i=0; i<num.length; i++) {
		int colms=s.nextInt();
		num[i]=new int[colms]; // here we defining the size of the column
	}
	System.out.println();
	
	// inserting the value of the jagged Array
	System.out.println("Please entre the value for jagged array");
	for(int i=0; i<num.length; i++) {
		System.out.println("Entre the value for the Row "+(i+1));
		for(int j=0; j<num[i].length; j++) {
			num[i][j]=s.nextInt();
		}
	}
	System.out.println();
	
	// Printing the value of the jagged array
	System.out.println("Here we are going to print the element of the jagged array:");
	for(int i=0; i<num.length; i++) {
		for(int j=0; j<num[i].length; j++) {
			System.out.print(num[i][j]+"  ");
		}
		System.out.println();
	}
	
}
}
