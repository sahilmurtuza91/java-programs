package collection_framework;
import java.util.HashSet;
public class HashSet_uses {
public static void main(String[] args) {
	System.out.println("Here we are performing the Hashset");
	HashSet<Integer> h1= new HashSet<>();
	h1.add(67);
	h1.add(45);
	h1.add(36);
	h1.add(67);
	System.out.println(h1);
	h1.contains(56);
}
}
