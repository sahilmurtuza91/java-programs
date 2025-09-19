package methodsJava;
import java.util.Scanner;
public class StaticMethod {
	static int sum(int x, int y) {
		int add=x+y;
		return add;
	}
public static void main(String[] args) {
	System.out.println("here we are going to perform the static method:");
	Scanner s=new Scanner(System.in);
	System.out.println("Entre two number to sum it");
	int a,b;
	a=s.nextInt();
	b=s.nextInt();
	int c;
	c=sum(a,b); // here we don't need to call the method by creating the object because the method is static
	System.out.println("the sum of the two number is "+c);
	s.close();
}
}
