package methodOverriding;

class A{
	int x;
	public void first() {
		System.out.println("This is the first Method of class A");
	}
	public void second() {
		System.out.println("This is the second Method of class A");
	}
}
class B extends A{
	int y;
	@Override
	public void first() {
		System.out.println("This is the first method of the class B");
	}
	public void third() {
		System.out.println("This is the third method of the class B");
	}
}
public class Methodoverriding {
public static void main(String[] args) {
	System.out.println("-----:Performing the Method Overriding:-----");
	// creating the object of class A
	A AObject=new A();
	AObject.first();    // calling the first method of the class A
	AObject.second();  //  calling the Second method of the class A
	
	// Creating the object of the class B
	B BObject=new B();
	BObject.first();   //calling the first method of the class B
	BObject.third();  //calling the third method of the class B
	
}
}
