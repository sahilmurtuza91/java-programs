package abstraCtclasses_and_Interface;


interface camera1{
	void takesnap();
	void recording();
	default void recordingIN4k() {   // here we have to use default because it is not defined in another class and it cause error and it is added in so it is not defined in implemented class
		System.out.println("Here we are recording the videp in 4K");
	}
	static void charging() {
		System.out.println("change the system....");
	}
}
interface wifi1{
	String []network();
	
}
class phone1{
	void call() {
		System.out.println("calling....");
	}
	void recivecall() {
		System.out.println("reviving the call....");
	}
}
class smartphone1 extends phone1 implements camera1,wifi1{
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
public class StaticMethod {
public static void main(String[] args) {
	smartphone1 obj=new smartphone1();
	obj.call();
	obj.recivecall();
	obj.recording();
	obj.takesnap();
	String []availableNetworks=obj.network();
	for(String i:availableNetworks) {
		System.out.println("Network: "+i);
	}
	obj.recordingIN4k();
//	obj.charge();  ---> this will gives an erro becaue static is call by interface name not object
	camera1.charging();
}
	
	
}
