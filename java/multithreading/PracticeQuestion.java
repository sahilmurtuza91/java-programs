package multithreading;

class muQuestionThread1 extends Thread{
	public void run() {
		while(true) {
			System.out.println("Goodmorning");
		}
	}
}
class muQuestionThread2 extends Thread{
	public void run() {
		while(true) {
			System.out.println("Welcome to SahilCoding");
//			try {
//				Thread.sleep(200);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
		}
	}
}
public class PracticeQuestion {
public static void main(String[] args) {
	muQuestionThread1 t1=new muQuestionThread1();
	muQuestionThread2 t2=new muQuestionThread2();
	t1.setPriority(Thread.MAX_PRIORITY);
	System.out.println("The priority is "+t1.getPriority());
	t1.start();
	t2.start();
}
}
