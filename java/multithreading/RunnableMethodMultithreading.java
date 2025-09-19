package multithreading;

class myRunnablethread1 implements Runnable{
	public void run() {
		while(true) {
			System.out.println("this is my first runnable thread 1");
			System.out.println("I feels very happy after creating the my first runnable method thread");
		}
	}
}
class myRunnablethread2 implements Runnable{
	public void run() {
		while(true) {
			System.out.println("this is my Second runnable thread 2");
			System.out.println("I feels very happy ");
		}
	}
}
public class RunnableMethodMultithreading {
public static void main(String[] args) {
	System.out.println("Here we are creating the multithreading usig the runnable threading method");
	myRunnablethread1 t1=new myRunnablethread1();
	
	myRunnablethread2 t2=new myRunnablethread2();
	Thread th1=new Thread(t1);
	Thread th2=new Thread(t2);
	th1.start();
	th2.start();
}
}
