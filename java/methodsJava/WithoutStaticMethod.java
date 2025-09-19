package methodsJava;
import java.util.Scanner;
public class WithoutStaticMethod {
	int sum(int a, int b) {
		// here we can change the value of a and b will not effect the value of a and b in the main class or it will not change the original value
		a=a+10;
		b=b+10;
		System.out.println("Here we are going to print the chnaged value of a and b in the method 'a' = "+a+" and 'b' = "+b);
		return a+b;
	}
public static void main(String[] args) {
	System.out.println("Here we are creating a method withoud static so it need to create an object to call the method");
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the two number to sum: ");
	int a,b;
	a=s.nextInt();
	b=s.nextInt();
	WithoutStaticMethod obj=new WithoutStaticMethod();
	
	System.out.println(obj.sum(a,b));
	System.out.println("Here we are going to print the original value of a and b is 'a'= "+a+" and 'b'= "+b);
	s.close();
}
}
