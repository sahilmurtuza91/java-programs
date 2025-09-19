package oops_java;

class myconstructor{
	int x;
	//Copy Constructor
	public myconstructor() {
		System.out.println("This is the default Constructor");
	}
	//parametrized Constructor
	public myconstructor(int x) {
		this.x=x;
		System.out.println("This is the another type of constructor that is parametrized constructor "+x);
	}
	//copy constructor
	public myconstructor(myconstructor obj) {
		this.x=obj.x;
		System.out.println("This is also an another type of constructor and that is copyconstructor "+x);
	}
}
public class ConstuctorTypes {
public static void main(String[] args) {
	System.out.println("Here we are performing the types of constructor");
	myconstructor obj=new myconstructor();
	myconstructor obj1=new myconstructor(6);
	myconstructor obj2=new myconstructor(obj1);
	
}
}
