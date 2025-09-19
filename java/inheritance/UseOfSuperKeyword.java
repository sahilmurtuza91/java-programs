package inheritance;
class Base2{
	int x=20;
	public void com() {
		System.out.println("This is the first base class: ");
		System.out.println("from the base class the value of the x is "+x);
	}
}
class Derived2 extends Base2{
	int x=50;
	public void com2() {
		System.out.println("This is the first Derived class");
		System.out.println("From the derived class the value of the derived class x is "+x);
		System.out.println("From the derived class the value of the base class x is "+super.x);
	}
}


// Another uses of the super keyword

class Base3{
	public void display() {
		System.out.println("This is the third base class");
	}
}
class Derived3 extends Base3{
	public void display() {
		System.out.println("This is the third derived class");
		super.display();
	}
}
public class UseOfSuperKeyword {
public static void main(String[] args) {
	System.out.println("-----:Uses of the derived class:-----");
//	Derived2 obj=new Derived2();
//	obj.com2();
	
	Derived3 obj3=new Derived3();
	obj3.display();
	
}
}
