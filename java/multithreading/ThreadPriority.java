package multithreading;

class myThreadPriority extends Thread{
	myThreadPriority(String name){
		super(name);
	}
	public void run() {
//		while(true) {
			System.out.println(this.getName());
//		}
	}
}
public class ThreadPriority {
public static void main(String[] args) {
	myThreadPriority t1=new myThreadPriority("Sahil Murtuza + most inmortant");
	myThreadPriority t2=new myThreadPriority("Abdullah");
	myThreadPriority t3=new myThreadPriority("jaibullah");
	myThreadPriority t4=new myThreadPriority("Khalid");
	t1.setPriority(Thread.MAX_PRIORITY);
	int n=t1.getPriority();
	System.out.println(n);
	t2.setPriority(Thread.MIN_PRIORITY);
	t3.setPriority(Thread.NORM_PRIORITY);
	t4.setPriority(Thread.MIN_PRIORITY);
	t1.start();
	t2.start();
	t3.start();
	t4.start();
}
}
