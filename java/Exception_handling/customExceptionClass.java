package Exception_handling;
import java.util.Scanner;
class myexception extends Exception{
	public String toString() {
		return "I am to string";
	}
	public String getMessage() {
		return "I am getMessage";
	}
}
public class customExceptionClass {
public static void main(String[] args) {
	System.out.println("Here we are performing the the cudtom exception in java");
	int a;
	Scanner sc=new Scanner(System.in);
	a=sc.nextInt();
	if(a<9) {
		try {
			throw new myexception();
		}
		catch(Exception e){
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			e.printStackTrace();
			
		}
	}
}
}
