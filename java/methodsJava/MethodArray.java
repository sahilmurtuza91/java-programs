package methodsJava;

public class MethodArray {
	int change(int [] arr) {
		arr[0]=42;
		System.out.println("Changed value of array in method of index 0 is "+arr[0]);
		return 0;
	}
public static void main(String[] args) {
	System.out.println("performing the Methd in array ");
	// if the method change the value of an array then the original array value will also be changed
	int [] marks= {53,67,87,97};
	System.out.println("original value of an array of index 0 is before calling the method "+marks[0]);
	MethodArray obj=new MethodArray();
	obj.change(marks);
	System.out.println("original value of an array of index 0 After calling the method is "+marks[0]);
	System.out.println("NOTE:-- So that in case of array the value will change because it will pass its references");
	
	
}
}
