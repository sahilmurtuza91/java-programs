package collection_framework;
import java.util.ArrayDeque;
public class ArrayDeque_uses {
public static void main(String[] args) {
	ArrayDeque<Integer>l1=new ArrayDeque<>();
	l1.add(2);
	l1.addFirst(7);
	System.out.println(l1.peekFirst());
	l1.offerFirst(9);
	l1.offerLast(8);
	l1.addLast(78);
	System.out.println("Printing the element of the ArrayDeque");
	for(int i:l1) {
		System.out.println(i);
	}
	System.out.println(l1.size());
	
	
	System.out.println();
	
//	l1.remove(value to remove);
	l1.removeFirst();
	System.out.println("Printing the element after removing element");
	for(int i:l1) {
		System.out.println(i);
	}
	
	
}
}
