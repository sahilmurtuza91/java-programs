package Multidimentionalarray;
import java.util.Scanner;
public class threeDimensionalArray {
public static void main(String[] args) {
	System.out.println("perfominng three dimensional Array");
	java.util.Scanner s=new Scanner(System.in);
	int [][][] num=new int [3][3][3];
	System.out.println("Enter the element ");
	for(int i=0; i<3; i++) {
		for(int j=0; j<3; j++) {
			for(int k=0; k<3; k++) {
				num[i][j][k]=s.nextInt();
			}
		}
	}
	System.out.println();
	System.out.println("Printing the element of the 3-D Array");
	for(int i=0; i<3; i++) {
		for(int j=0; j<3; j++) {
			for(int k=0; k<3; k++) {
				System.out.print(num[i][j][k]+"  ");
			}
			System.out.println();
		}
		System.out.println();
	}
	
}
}
