package Exceptions;

public class SIOOBE {
	public static void main(String[] args) {
		try {
			String s = "Java";
			System.out.println(s.charAt(0));
			System.out.println(s.charAt(3));
			System.out.println(s.charAt(7));
		}catch(StringIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}
}
