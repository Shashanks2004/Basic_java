package Exceptions;

public class SpecificContainer {
	public static void main(String[] args) {

		try {
			System.out.println(25/0);
	    }catch(ArithmeticException e) {
		    e.printStackTrace();
		}
	}
}

