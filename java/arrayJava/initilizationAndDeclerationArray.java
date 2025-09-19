package arrayJava;
import java.util.Scanner;
public class initilizationAndDeclerationArray {
public static void main(String[] args) {
	System.out.println("Here we are going to perform the arry initilazition or decleration");
	System.out.println("Here we are going to make an array to store the marks of five student");
	int [] marks=new int[5]; // This is the initilization and declleration of the array.
	//  here "marks" is Reference and "new int" is object
	Scanner s=new Scanner(System.in);
	System.out.println("Entre the marks of the five student: ");
	for(int i=0; i<5; i++) {
		marks[i]=s.nextInt();
	}
	System.out.println("Now we are goiing to print the marks of the five student");
	for(int i=0; i<5; i++) {
		System.out.println(marks[i]);
	}
	
	System.out.println();
	
	// Another way to initialize and decleration of an arry
	System.out.println("Here we are going to use another way to initilize the arry and alo memory allocate");
	System.out.println("Here we are going to store the age of five student");
	int [] age; // this is the decleration of the array
	age=new int[5]; // this is the memory allocation of the array age
	System.out.println("Please entre the age of the five student");
	for(int i=0; i<5; i++) {
		age[i]=s.nextInt();
	}
	System.out.println("Now we are going to print the age enterd by the user");
	for(int i=0; i<5; i++) {
		System.out.println(age[i]);
	}
	
	
// Another method to initialize and declearation of an array
	System.out.println();
	System.out.println("Another method to initialize and declearation of an array");
	System.out.println("Here we are creating an array that will store the name of three student");
	String [] name= {"Sahil Murtuza","MD Abdullah","Jaibullah Khan"};
	System.out.println("Now we are going to print the name of the three student");
	for(int i=0; i<3; i++) {
		System.out.println(name[i]);
	}
	
	// here we can also find the length of array
	System.out.println();
	System.out.println("Here we are going to find the length of an array");
	System.out.println("Here we are goinf to print the length of name array");
	System.out.println(name.length);
	

}
}
