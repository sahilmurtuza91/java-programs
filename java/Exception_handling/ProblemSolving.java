package Exception_handling;
class myaddtionException extends Exception{
	public String toString() {
		return "8 and 9 cant be add";
	}
	public String getMessage() {
		return "simeting";
	}
}
class maxnumbernotgreater extends Exception{
	public String toString() {
		return "can't take the number greater then 100";
	}
	public String getMessage() {
		return "getMessage";
	}
}

class customCalculator{
	double addition(double a, double b) throws myaddtionException,maxnumbernotgreater{
		if(a>100 || b>100) {
			throw new maxnumbernotgreater();
		}
		if(a==8 || b==9 || b==8 || a==9) {
			throw new myaddtionException();
		}
		return a+b;
	}
}
public class ProblemSolving {
public static void main(String[] args) throws myaddtionException,maxnumbernotgreater{
	customCalculator c= new customCalculator();
	c.addition(8, 9);
}
}
