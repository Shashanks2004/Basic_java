package Exceptions;

public class GenericContainer {
	public static void main(String[] args) {

		try {
			System.out.println(25/0);
	    }catch(Exception e) {
		    System.out.println(e.getMessage());
		}
	}
}
