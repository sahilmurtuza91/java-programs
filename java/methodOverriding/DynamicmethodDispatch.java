package methodOverriding;

class phone{
	public void time() {
		System.out.println("12:36 pm");
	}
	public void name() {
		System.out.println("I am the normal Nokia phone");
	}
}
class Smartphone extends phone{
	public void play() {
		System.out.println("Play Music...");
	}
	@Override
	public void name() {
		System.out.println("I am the SmartPhone and i have the more features as compare to normal phone");
	}
}
public class DynamicmethodDispatch {
public static void main(String[] args) {
	System.out.println("-----:Performing the Dynamic Method Dispatch:-----");
	
	phone obj=new Smartphone();
	obj.time();
	obj.name();
//	obj.play();  not possible 
	
//	Smartphone obj2=new phone(); this is also not possible
//	obj2.name();   this is also not possible
	
}
}
