package abstraCtclasses_and_Interface;

interface sampleParentInterface{
	void meath1();
	void meath2();
}
interface SampleChileInterface extends sampleParentInterface{
	void meath3();
	void meath4();
}
class child implements SampleChileInterface{
	public void meath1() {
		System.out.println("Meath1");
	}
	public void meath2() {
		System.out.println("Meath2");
	}
	public void meath3() {
		System.out.println("Meath3");
	}
	public void meath4() {
		System.out.println("Meath4");
	}
}
public class InheritanceInterface {
public static void main(String[] args) {
	child c1=new child();
	c1.meath1();
	c1.meath2();
	c1.meath3();
	c1.meath4();
}
}
