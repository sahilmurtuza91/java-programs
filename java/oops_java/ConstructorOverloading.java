package oops_java;

class Myconstructor{
	private int id;
	private String name;
	private int num;
	public Myconstructor(){
		System.out.println("Good Morning");
	}
	public Myconstructor(int id, String name) {
		System.out.println("The name of the employee is "+name+" and their id is "+id);
	}
	public Myconstructor(int id, String name, int num) {
		System.out.println("This is the new employee if our company and their name is "+name+" and id "+id+"andteir number of joining is "+num);
	}
	public void thank() {
		System.out.println("Thanks for your convinence!...");
	}
}
public class ConstructorOverloading {
public static void main(String[] args) {
	System.out.println("Here we are going to use the constructor overloading");
	Myconstructor obj=new Myconstructor();
	Myconstructor obj1=new Myconstructor(437,"Sahil");
	Myconstructor obj2=new Myconstructor(765,"Khalid",49);
	obj1.thank();
}
}
