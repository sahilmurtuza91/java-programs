package Advance2_javaDocs;

public class SecondJavaDocs {
	
    /**
     * Calculates the sum of two integers.
     *
     * @param x the first integer
     * @param y the second integer
     * @return the sum of x and y
     * @throws ArithmeticException if an overflow occurs (hypothetical here)
     * @deprecated This method is deprecated. Use Math.addExact(x, y) instead.
     */
	 public int sum(int x, int y) {
		return x+y;
	}
public static void main(String[] args) {
System.out.println("my name is sahil");

}
}
