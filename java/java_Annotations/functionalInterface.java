package java_Annotations;
@FunctionalInterface
interface body{
	void count();
//	void language();
}
class mybody implements body{
	public void count() {
		System.out.println("This is the counyt of your life");
	}
}
public class functionalInterface {
public static void main(String[] args) {
	body obj =new mybody();
	obj.count();
}
}
