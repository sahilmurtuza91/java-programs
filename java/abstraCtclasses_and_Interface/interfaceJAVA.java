package abstraCtclasses_and_Interface;

interface bycycle{    // in interface class word is not required before the name of the class
	int a=56; 			// here properties is define
	void applybreak();
	void applyspeed();
}
interface horn{     // interface support multiple inheritance
	void sloHorn();
	void fastHorn();
}
class Avoncycle implements bycycle, horn{   // in interface for the inheriting the parent class implements is used instead of extends
	public void applybreak() {
		System.out.println("Applyinng the break...");
	}
	public void applyspeed() {
		System.out.println("Applying the speed...");
	}
	public void sloHorn() {
		System.out.println("Slow horn pee pee");
	}
	public void fastHorn() {
		System.out.println("Fast horn pee pee");
	}
}
public class interfaceJAVA {
public static void main(String[] args) {
	bycycle sahilCycle=new Avoncycle();
//	sahilCycle.a=56;  ////---> this is not possible if an properties is define once 
	sahilCycle.applybreak();
	sahilCycle.applyspeed();
	
	
	horn sahilCycle2=new Avoncycle();
	sahilCycle2.sloHorn();
	sahilCycle2.fastHorn();
}
}
