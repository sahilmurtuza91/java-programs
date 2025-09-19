package MethodOverloading;

public class variableArguments {
	int sum(int ...arr) {
		// This will available as int [] arr
		int result=0;
		for(int a:arr) {
			result=result+a;
		}
		return result;
	}
	int sum2(int a, int ...args) { // this will take at least one variable not like previous method
		int result=a;
		for(int p:args) {
			result=result+p;
		}
		return result;
	}
public static void main(String[] args) {
	System.out.println("Here we are going to perform a method that have variable arguments");
	
	variableArguments obj=new variableArguments();
	System.out.println(obj.sum()); // this will store 0 value to the variable arr and return final result as 0
	System.out.println(obj.sum(1));
	System.out.println(obj.sum(4,5,6));
	System.out.println(obj.sum(5,6,8,9));
	
	System.out.println();
	System.out.println(obj.sum2(1));
	System.out.println(obj.sum2(2,3));
	System.out.println(obj.sum2(4,5,6));
	System.out.println(obj.sum2(2,4,6,8,9));
}
}
