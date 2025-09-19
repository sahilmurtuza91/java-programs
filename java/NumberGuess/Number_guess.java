package NumberGuess;
import java.util.Random;
import java.util.Scanner;
class game{
	int num=0;;
	int myNum;
	int min=1;
	int max=100;
	Random r=new Random();
	Scanner s=new Scanner(System.in);
	public game() {
		num=r.nextInt(((max - min) + 1) + min);
	}
	public void setnumber() {
		System.out.println("Guess the number:...");
		myNum=s.nextInt();
		
	}
	public void guessnumber() {
		int count=1;
		while(myNum!=num) {
			count++;
			if(myNum>num) {
				System.out.println("Too high! Try a lower number");
		
			}
			else{
				System.out.println("Too low! Try a higher number.");
			}
			myNum=s.nextInt();
		}
		System.out.println("Finally you guess the number in "+count+" times");
		System.out.println("the guess number is "+myNum);
		
	}
}
public class Number_guess {
public static void main(String[] args) {
	System.out.println("Here we are creating a game to guess the number: ");
	System.out.println("Lets play the game.....");
	game obj=new game();
	obj.setnumber();
	obj.guessnumber();
}
}
