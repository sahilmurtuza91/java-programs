package generic_class;

import java.util.ArrayList;

public class Builtin_genericClass {
public static void main(String[] args) {
//	ArrayList obj=new ArrayList();
//	obj.add(45);
//	obj.add("sahil");  --> this will cause an error
//	int a=(int) obj.get(1);   // --> This need to cast manually everythime
	
//	System.out.println(a);
	
	// Creating a Built-in Generic class
	ArrayList<Integer> obj=new ArrayList<>();
	obj.add(34);
	System.out.println(obj.get(0));
}
}
