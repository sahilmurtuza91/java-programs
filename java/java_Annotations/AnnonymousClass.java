package java_Annotations;
interface demoAno{
	void meath1();
	void meath2();
}
//class myAno implements demoAno{
//
//	@Override
//	public void meath1() {
//		System.out.println("This is meth1 class");
//		
//	}
//
//	@Override
//	public void meath2() {
//		System.out.println("This is meth2 class");
//		
//	}
//	
//}
public class AnnonymousClass {
public static void main(String[] args) {
//	demoAno obj=new myAno();
//	obj.meath1();
	
	demoAno obj=new demoAno() {

		@Override
		public void meath1() {
			System.out.println("This is meth1 class");
			
		}

		@Override
		public void meath2() {
			System.out.println("This is meth2 class");
			
		}
		
	};
	obj.meath1();
}
}
