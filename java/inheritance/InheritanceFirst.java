package inheritance;
class Base{
	int x;
	public void setX(int x) {
		this .x=x;
		System.out.println("I am in the Base class of this inheritance");
	}
	public int getX() {
		return x;
	}
}
class Derived extends Base{
	int y;
	public void setY(int y) {
		this.y=y;
		System.out.println("hey am in the Derived class of this Ihneritance");
	}
	public int getY() {
		return y;
	}
}
public class InheritanceFirst {
public static void main(String[] args) {
	Base obj=new Base();
	Derived obj2=new Derived();
	// calling the base class function using the base class object
	System.out.println("Calling the base function from the base class object");
	obj.setX(4);
	System.out.println(obj.getX());
	
	// Calling the base class method by using the derived class object
	System.out.println("Calling the base function from the Derived class object");
	obj2.setX(45);
	System.out.println(obj2.getX());
	
	// Calling the Derived class function or object by using the derived class object
	System.out.println("Calling the Derived function from the Derived class object");
	obj2.setY(89);
	System.out.println(obj2.getY());
	
}
}
