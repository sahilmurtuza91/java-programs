package oops_java;
import java.util.Scanner;
class Cylinder{
	Scanner s=new Scanner(System.in);
	private int radius;
	private int height;
	
	public Cylinder() {
		System.out.println("Enter the radius of the cylinder");
		radius=s.nextInt();
		System.out.println("Enter the height of the radius of the cylinder");
		height=s.nextInt();
	}
	public int getRadius() {
		return radius;
	}
	public int getHeight() {
		return height;
	}
	public void SurfaceArea() {
		System.out.println("The surface area of a cylinder is "+(2*3.14*(height+radius)));
	}
	public void Volume() {
		System.out.println("The volume of the cylinder is "+(3.14*(radius*radius)));
	}
}
public class PracticeSetConstructor {
public static void main(String[] args) {
	System.out.println("Practice set for the Constructor");
	Cylinder obj=new Cylinder();
	System.out.println("radius:- "+obj.getRadius());
	System.out.println("height:- "+obj.getHeight());
	obj.SurfaceArea();
	obj.Volume();
}
}
