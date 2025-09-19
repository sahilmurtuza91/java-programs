package multithreading;

class mythread extends Thread{
	public void run() {
		while(true) {
			System.out.println("This is my first thread class");
			System.out.println("I feel Happy...");
			
		}
		}
}
class mythread2 extends Thread{
	public void run() {
	while(true) {
		System.out.println("This is my second class of multithreading ");
		System.out.println("I feel more happy");
		}
	}

}
public class Start_run_multithreading {
public static void main(String[] args) {
	System.out.println("Here we are going to perform the multithreading");
	mythread t1=new mythread();
	mythread2 t2=new mythread2();
	t1.start();
	t2.start();
}
}
