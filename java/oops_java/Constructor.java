package oops_java;
import java.util.Scanner;
class MyMainEmployee{
	private int id;
	private String name;
	Scanner s=new Scanner(System.in);

	public MyMainEmployee() {
		System.out.println("      Good Morning      ");
		System.err.println("----------------------");
		System.out.print("Enter the name of your main employee: ");
		name=s.nextLine();
		System.out.print("Enter the id of the same employee: ");
		id=s.nextInt();
	}
	public String getname() {return name;}
	
	public int getId() {return id;}
	
}
public class Constructor {
public static void main(String[] args) {
	System.out.println("Here we are going to perform the Constructor operation");
	MyMainEmployee obj=new MyMainEmployee();
	System.out.println("The Emoployee name is '"+obj.getname()+"'");
	System.out.println(" and their id is '"+obj.getId());
	
}
}
