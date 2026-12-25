package CustomExceptions;

import java.util.Scanner;

class InvalidBatteryException extends ArithmeticException {
	InvalidBatteryException(String message){
		super(message);
	}
}

public class CheckBatteryPercentage {
	public static void main(String[] args) {
		try {
			System.out.print("Enter battery percentage : ");
			int per = new Scanner(System.in).nextInt();
			if(per>0 && per<=100) {
				if(per==100) {
					throw new InvalidBatteryException("Battery is full u can use it");
				}else if(per>=0 && per<=99) {
					System.out.println("Place battery to recharge");
				}
			}else {
				throw new InvalidBatteryException("Invalid battery percetage");
			}
		}catch(InvalidBatteryException e) {
			System.out.println(e.getMessage());
		}
	}
}
