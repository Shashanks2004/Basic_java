package CustomExceptions;

import java.util.Scanner;

class InvalidMObileNumberException extends ArithmeticException {
	public InvalidMObileNumberException(String message) {
		super(message);
	}
}
public class CheckMobileNumber {
	public static void main(String[] args) {
		try {
			System.out.println("Enter mobile number");
			String mob = new Scanner(System.in).next();
			if(mob.length()==10) {
				char c = mob.charAt(0);
				if( c=='9' || c=='8' || c=='7' || c=='6' ) {
					System.out.println("Valid mobile number");
				}else {
					throw new InvalidMObileNumberException("Mobile number should start with 9,8,7 or 6");
				}
			}else {
				throw new InvalidMObileNumberException("Mobile number should be of 10 digits");
			}
		}catch(InvalidMObileNumberException e) {
			System.out.println(e.getMessage());
		}
	}
}
