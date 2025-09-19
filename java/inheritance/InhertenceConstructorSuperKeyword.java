package inheritance;
class Base1{
	public Base1(){
		System.out.println("I am the default constructor of the Base class:");
	}
	public Base1(int x) {
			System.out.println("I am the overloaded constructor of the Base class with the value of x is "+x);
	}
}
class Derived1 extends Base1{
	public Derived1() {
		System.out.println("I am the default constructor of the Derived class:");
	}
	public Derived1(int x,int y) {
		super(x); // this will leads to class the parameterized constructor of Base class
		System.out.println("I am the overloaded constructor of the Derived class with the value of y is "+y);
	}
}
class DerivedChild extends Derived1{
	public DerivedChild(){
		System.out.println("I am the default constructor of the DerivedChild class:");
	}
	public DerivedChild(int x,int y, int z) {
		super(x,y); // this will leads to class the parameterized constructor of Derived class
		System.out.println("I am the overloaded constructor of the DerivedChild class with the value of z is "+z);
	}
}
public class InhertenceConstructorSuperKeyword {
public static void main(String[] args) {
	System.out.println("-----:Uses of super keyword:-----");
//	DerivedChild dc=new DerivedChild();
	DerivedChild dc1=new DerivedChild(23,56,98);  // If we don't use the super keyword in the parameterized constructor then it will call the default constructor of the parent class
	
}
}
