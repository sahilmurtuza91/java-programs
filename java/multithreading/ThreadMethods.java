package multithreading;

class myThreadMethod1 extends Thread{
	public void run() {
		int i=0;
		while(true) {
			System.out.println("This is first Thread 111");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
class myThreadMethod2 extends Thread{
	public void run() {
		while(true) {
			System.out.println("This is Second Thread 222");
		}
	}
}
public class ThreadMethods {
public static void main(String[] args) {
	myThreadMethod1 t1=new myThreadMethod1();
	myThreadMethod2 t2=new myThreadMethod2();
	t1.start();
//	try {
//		t1.join();
//	}
//	catch(Exception e) {
//		System.out.println(e);
//	}
	t2.start();
}
}
