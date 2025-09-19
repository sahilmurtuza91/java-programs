package java_Annotations;

public class supressWarning_Deprecated {
	@Deprecated
	void time() {
		System.out.println("The timing is 2pm");
	}
	public static void main(String[] args) {
		@SuppressWarnings("deprecation")
		supressWarning_Deprecated onj=new supressWarning_Deprecated();
		onj.time();
	}
}
