package recursion;

public class Factorial {
	int fact(int x) {
		if(x==0 || x==1) {
			return 1;
		}
		else {
			return x*fact(x-1);
		}
	}
public static void main(String[] args) {
	System.out.println("printing the factorial of a number using recursion");
	Factorial obj=new Factorial();
	System.out.println(obj.fact(5));
}
}
