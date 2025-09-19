package abstraCtclasses_and_Interface;
// Question 1

abstract class pen{
	abstract void write();
	abstract void refil();
}
class Fountainpen extends pen{
	void write() {
		System.out.println("Writing with the fountain pen");
	}
	void refil() {
		System.out.println("Refilling the fountain pen...");
	}
	void ChangeNib() {
		System.out.println("Chnaginge the nib of the fountain pen...");
	}
}

// question 2 Monkey class
class monkey{
	void jump() {
		System.out.println("Jumping function");
	}
	void bite() {
		System.out.println("The bite function is also Available");
	}
}
interface BasicAnimal{
	void eat();
	void sleep();
}
class Human extends monkey implements BasicAnimal{
	public void eat() {
		System.out.println("Human can eat");
	}
	public void sleep() {
		System.out.println("Human can also sleep");
	}
	void study() {
		System.out.println("Human can study");
	}
}


//Question 3 TelePhone

abstract class TelePhone{
	abstract void ring();
	abstract void lift(); 
	abstract void disconnect();
	
}
class SmartTelePhone extends TelePhone{
	void ring() {
		System.out.println("The Smart phone is ringing");
	}
	void lift() {
		System.out.println("The Smart phone is ringing");
	}
	void disconnect() {
		System.out.println("The smart phone is diconnected...");
	}
}


// Question4
interface TVRemote{
	void contral();
	default void play() {
		System.out.println("play the music....");
	}
}
interface SmartTVRemote extends TVRemote{
	void changeBattery();
	static void change() {
		System.out.println("Chnaging the channel");
	}
}
class TV implements SmartTVRemote{
	public void contral() {
		System.out.println("Controlling the channel of the TV");
	}
	public void changeBattery() {
		System.out.println("Changing the battery of the Remote");
	}
}
public class practiceQuestion {
public static void main(String[] args) {
	Fountainpen pen1=new Fountainpen();
	pen1.write();
	pen1.refil();
	pen1.ChangeNib();
	
	// Question 2 monkey class
	monkey h=new Human();
	h.bite();
	h.jump();
//	h.();  ////---->this will gives an error
	
	// Question 3 TelePhone
	TelePhone tp=new SmartTelePhone();
	tp.ring();
	
	// question 4 
	TV obj=new TV();
	obj.contral();
	obj.changeBattery();
	obj.play();
	SmartTVRemote.change();
	
}
}
