package oops_java;
import java.util.Scanner;


class employee{ // we can't create more then one public class in one java file and that one public class should match with the name of the java file
	int id;
	String name;
	int salary;
	void printDetails() {
		System.out.println("Name of the empolyee is "+name);
		System.out.println("The Employee id "+id);
		System.out.println("And their salary is "+salary);
	}
}
class student{
	String name;
	int roll;
	int age;
	String city;
	String branch;
	Scanner s=new Scanner(System.in);
	void fillDetails() {
		System.out.println("Enter the details of the student:");
		System.out.println();
		System.out.print("Enter the Name: ");
		name=s.nextLine();
		System.out.print("Enter the Roll no.: ");
		roll=s.nextInt();
		System.out.print("Enter the Age: ");
		age=s.nextInt();
//		After reading integers using nextInt(), the leftover newline (\n) in the input buffer causes nextLine() 
//		to read a blank line so that to solve it we have to only use s.nextLine(); to resolve the issue
		s.nextLine();
		System.out.print("Enter the City: ");
		city=s.nextLine();
		System.out.print("Enter the Branch: ");
		branch=s.nextLine();
	}
	void getdetails() {
		System.out.println("--------------------------------------------------");
		System.out.println("Here the student detals are: ");
		System.out.println("------------------------------------");
		System.out.println("Name of the student is '"+name+"'");
		System.out.println("Roll No. of the student is '"+roll+"'");
		System.out.println("Age of the student is '"+age+"'");
		System.out.println("City of the student is '"+city+"'");
		System.out.println("Branch of the student is '"+branch+"'");
		System.out.println("--------------------------------------------------");
	}
}
public class CustomeClass {
public static void main(String[] args) {
	System.out.println("Our first Custome Class");
	employee sahil=new employee();
	sahil.name="Sahil Murtuza";
	sahil.id=3446;
	sahil.salary=4546;
	
	// here we are going to printing the details of the employee name sahil murtuza
	sahil.printDetails(); // this will help us to print the details 
	// we can normally print the details like 
	System.out.println(sahil.name);
	
	System.out.println("Creating another object");
	employee abdullah=new employee();
	abdullah.name="Md Abdullah";
	abdullah.id=5732;
	abdullah.salary=4588;
	abdullah.printDetails();
	
	student obj=new student();
	obj.fillDetails();
	obj.getdetails();
	
	
}
}
