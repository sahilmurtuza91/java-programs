package multithreading;
class constructorThread extends Thread{
	constructorThread(String name){
		super(name);
	}
	public void run() {
		System.out.println("This is my first parametarize constructor thraed class ");
		System.out.println("the name of the thread is "+Thread.currentThread().getName());
	}
}
public class ConstructorWithArgumentString {
public static void main(String[] args) {
	constructorThread ct=new constructorThread("Sahil murtuza");
	ct.start();
	System.out.println("Thread id is "+ct.getId());
	System.out.println("Thread name is "+ct.getName());
	
}
}
