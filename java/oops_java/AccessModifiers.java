package oops_java;
import java.util.Scanner;
class myemployee{
	Scanner s=new Scanner(System.in);
	private int id;
	private String name;
	public void setName() {
		System.out.println("Enter the name of the empolyee");
		name=s.nextLine();
	}
	public void setId() {
		System.out.println("Enter the id of the Employee");
		id=s.nextInt();
	}
	public String getName() {
		return name;
	}
	public int getId() {
		return id;
	}
}
public class AccessModifiers {
public static void main(String[] args) {
	System.out.println("Here we are only using the private Access modifier");
	myemployee sahil=new myemployee();
//	sahil.name="Sahil Murtuza"   ----> This line gives an error because of private access modifier
	sahil.setName();
	sahil.setId();
	System.out.print("The name of the Employee is '"+sahil.getName());
	System.out.println("' and their id is '"+sahil.getId()+"'");
}
}
