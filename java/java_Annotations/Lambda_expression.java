package java_Annotations;
@FunctionalInterface
interface demolambda{
	void meath1();
}
//class sahil implements demolambda{
//	public void meath1() {
//		System.out.println("This is the first lambda class of the interface");
//	}
//}
public class Lambda_expression {
public static void main(String[] args) {
	System.out.println("Here we are performing the LOambda expression");
//	demolambda obj=new sahil();
//	obj.meath1();
	demolambda obj=()->{
		System.out.println("This is the first class by the using of the lambda class");
	};
	obj.meath1();
}
}
