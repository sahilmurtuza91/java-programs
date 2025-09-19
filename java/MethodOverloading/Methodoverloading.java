package MethodOverloading;

public class Methodoverloading {
	void foo() {
		System.out.println("Good morning bro!...");
	}
	int foo(int a) {
		System.out.println("Goodmorning bro "+a+" times!...");
		return 0;
	}
	int foo(int a, int b) {
		System.out.println("Good Morning bro "+(a+b)+" times");
		return 0;
	}
public static void main(String[] args) {
	System.out.println("Method Overloading will not depend upon return type");
	Methodoverloading obj = new Methodoverloading();
	int a=500;
	int b=200;
	obj.foo();
	obj.foo(a);
	obj.foo(a,b);
}
}
