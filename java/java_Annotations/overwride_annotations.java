package java_Annotations;
class override1{
	void time() {
		System.out.println("The timing is 12pm");
	}
}
class override2 extends override1{
	@Override
	void time() {
		System.out.println("The timing is 2pm");
	}
}
public class overwride_annotations {
public static void main(String[] args) {
	System.out.println("Here we are goiing to use the overwride annotations");
	override2 obj=new override2();
	obj.time();
}
}
