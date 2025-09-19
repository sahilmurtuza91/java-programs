package Exception_handling;
class myexception extends Exception{
	public String toString() {
		return "please use some positive radius";
	}
	public String getMessage() {
		return "please use some positive radius";
	}
}
public class UseOf_throw {
	public static double area(int r)throws myexception {
		if(r<0) {
			throw new myexception();
		}
		double ar=(3.148*r*r);
		return ar;
	}
	public static void divide(int a, int b) throws ArithmeticException{
		System.out.println(a/b);
	}
public static void main(String[] args) {
//	try {
//		area(-5);
////		divide(2,0);
//	} catch (myexception e) {
//		e.printStackTrace();
//	}
	try {
		divide(4,0);
	}
	catch(Exception e){
		System.out.println(e);
	}
}
}
