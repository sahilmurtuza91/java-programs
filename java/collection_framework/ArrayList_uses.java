package collection_framework;
import java.util.ArrayList;
public class ArrayList_uses {
public static void main(String[] args) {
	ArrayList<Integer>l1=new ArrayList<>();
	ArrayList<Integer>l2=new ArrayList<>(4);
	l2.add(51);
	l2.add(61);
	l2.add(71);
	l2.add(18);
	
	l1.add(5);
	l1.add(6);
	l1.add(7);
	l1.add(8);
	l1.add(1,12);  // this will add the 12 at index 2 and if we not giving the index then bydefault it will add to last of index
	for(int i=0; i<l1.size(); i++) {
		System.out.println(l1.get(i));
	}
	System.out.println();
	l1.set(1,56);  //--> this will replace the 1st index value with the value 56 and the previous value in the 1st index will not exist
	for(int i=0; i<l1.size(); i++) {
		System.out.println(l1.get(i));
	}
	System.out.println();
	l1.remove(3);  // --> this will remove the element from the index 3
	for(int i=0; i<l1.size(); i++) {
		System.out.println(l1.get(i));
	}
	System.out.println();
	// If we want to add the ArrayList in some other ArrayList
//	l1.addAll(l2);  //--> But this will add the element to its last so we want to add the in starting or specific gives index
	l1.addAll(0,l2);
	for(int i=0; i<l1.size(); i++) {
		System.out.println(l1.get(i));
	}
	
	System.out.println("Check wheather an element is present or not");
	System.out.println(l1.contains(98));
	
	System.out.println(l1.isEmpty());
	
	l1.clear();
	System.out.println(l1.isEmpty());
	
}
}
