package dataType;
import java.util.Scanner;
public class calculator_cbse_result {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	System.out.println("Entre the marks of five subjects to find the percentage of your result:");
	System.out.println("Entre the marks of First subject: ");
	int a=s.nextInt();
	System.out.println("Entre the marks of Second subject: ");
	int b=s.nextInt();
	System.out.println("Entre the marks of Third subject: ");
	int c=s.nextInt();
	System.out.println("Entre the marks of Fourth subject: ");
	int d=s.nextInt();
	System.out.println("Entre the marks of Fifth subject: ");
	int e=s.nextInt();
	System.out.println("The full marks of your exam is "+(a+b+c+d+e)+" out of 500");
	float x=((a+b+c+d+e)/500f)*100;
	System.out.println("The total percentage of your in this CBSE exam is "+x);
	s.close();
	
}
}
