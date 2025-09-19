package abstraCtclasses_and_Interface;

interface camera3{
	void takesnap();
	void recording();
	default void recordingIN4k() {   // here we have to use default because it is not defined in another class and it cause error and it is added in so it is not defined in implemented class
		System.out.println("Here we are recording the videp in 4K");
	}
}
interface wifi3{
	String []network();
	
}
class phone3{
	void call() {
		System.out.println("calling....");
	}
	void recivecall() {
		System.out.println("reviving the call....");
	}
}
class smartphone3 extends phone3 implements camera3,wifi3{
	public String[] network(){
		String []net= {"sahil","khaild","Abdulah"};
		return net;
	}
	public void takesnap() {
		System.out.println("taking an snap and save it in memory");
	}
	public void recording() {
		System.out.println("tanke an snap and record it");
	}
}
public class PolymorphismUsingInterface {
public static void main(String[] args) {
	phone3 p1=new smartphone3(); //---> here the object is created by the referencing of phone3 so it only allow phon3 methods
	p1.call();
	p1.recivecall();
//	p1.takesnap(); ---> this is not allowed
}
}
