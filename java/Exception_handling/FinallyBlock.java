package Exception_handling;

public class FinallyBlock {
	public static int greet() {
		int a=10; int b=0;
		try {
			int c=a/b;
			return c;
		}
		catch(Exception e){
			System.out.println(e);
		}
		finally {
			System.out.println("This is the final block of the code.....");
		}
		return -1;
	}
public static void main(String[] args) {
	greet();
	int a=5;
	int b=9;
	while(true) {
		try {
			System.out.println(a/b);
		}
		catch(Exception e) {
			System.out.println(e);
			break;
		}
		finally {
			System.out.println("This is final block of the second try and catch");
		}
		b--;
	}
	
	int d=9;
	int p=0; try {
		System.out.println(d/p);
	}
	finally {
		System.out.println("This is the finally block but in this code we can't use the finally block");
	}
}
}
