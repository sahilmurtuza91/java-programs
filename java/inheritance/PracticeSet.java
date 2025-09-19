package inheritance;


class circle{
	int radius;
	 public circle(int radius){
		this .radius=radius;
	}
	public void getarea() {
		System.out.println("The area of the circle is: "+(2*3.14*radius*radius));
	}
}
class cylinder extends circle{
	int height;
	public cylinder(int radius,int height) {
		super(radius);
		this.height=height;
	}
	@Override
	public void getarea() {
		super.getarea();
		System.out.println("The area of the cylinder is "+(2*3.14*radius)*(radius+height));
	}
	public void getvolume() {
		System.out.println("The voluume of the cylinder is "+3.14*radius*radius*height);
	}
}
public class PracticeSet {
public static void main(String[] args) {
	System.out.println("PracticeSet");
	cylinder obj=new cylinder(4,9);
	obj.getarea();
	obj.getvolume();

}
}
