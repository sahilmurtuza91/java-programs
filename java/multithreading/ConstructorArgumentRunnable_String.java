package multithreading;
class constructorThread2 implements Runnable{
	public void run() {
		System.out.println("Here we are performing the constructor of thraed with two arguments one is runnable and other is string name");
		System.out.println("Thread is "+Thread.currentThread().getId());
		System.out.println("Name of the thraed is "+Thread.currentThread().getName());
	}
}
public class ConstructorArgumentRunnable_String {
public static void main(String[] args) {
	constructorThread2 t1=new constructorThread2();
	Thread th1=new Thread(t1,"sahil Murtuza");
	th1.start();
	
}
}
