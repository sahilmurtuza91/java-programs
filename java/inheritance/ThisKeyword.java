package inheritance;
class sahil{
	int x;
	 public void age(int x) {
		 this.x=x;  //refers to current object
		 System.out.println(x);
		 
	 }
}
class sahil1{
	int y;
	public sahil1 my() {
		return this;
	}
}
public class ThisKeyword {
public static void main(String[] args) {
	System.out.println("Uses of this keyword");
	sahil obj=new sahil();
	obj.age(5);
	sahil1 obj2=new sahil1();
	System.out.println(obj2.my());
}
}
