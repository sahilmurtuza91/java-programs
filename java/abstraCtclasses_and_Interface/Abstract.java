package abstraCtclasses_and_Interface;

abstract class vechicle{
	abstract void start();
	void stop() {
		System.out.println("The vechicle is stope...");
	}
}
class car extends vechicle{
	@Override
	void start() {
		System.out.println("The car is strat by the help of the key");
	}
}
class bike extends vechicle{
	@Override
	void start() {
		System.out.println("The bike is started by the help of kik");
	}
}
//class truck extends vechicle{  ----> in this class if we are not implementing the start methid thenm it willl gives an error that is compile time error
//	void tr() {
//		System.out.println("This is the truck");
//	}
//}
public class Abstract {
public static void main(String[] args) {
	System.out.println("here we are going to perform the abstract meythod");
	vechicle v1=new car();  // this is polymorphism and dynamic dispatch
	vechicle v2=new bike();  // this is polymorphism and dynamic dispatch
	v1.start();
	v2.start();
	v1.stop();
}
}
