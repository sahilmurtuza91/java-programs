package generic_class;
class Box<T1,T2>{
	private T1 value1;
	private T2 value2;
	public T2 getValue2() {
		return value2;
	}
	public void setValue(T1 value1,T2 value2) {
		this.value2 = value2;
		this.value1=value1;
	}
	public T1 getValue1() {
		return value1;
	}
}
public class CustomgenericClass {
public static void main(String[] args) {
	Box<String, Integer>StrinIntgBox=new Box();
	StrinIntgBox.setValue("sahil",20);
	System.out.println(StrinIntgBox.getValue1()+" : "+StrinIntgBox.getValue2());
}
}
