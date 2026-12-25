package CustomExceptions;

import java.util.Scanner;

class InvalidTicketException extends IllegalArgumentException {
	InvalidTicketException(String message){
		super(message);
	}
}

public class CheckTicketBooking {
	public static void main(String[] args) {
		try {
			System.out.print("Enter seat number : ");
			int seat = new Scanner(System.in).nextInt();
			if(seat>0 && seat<=45) {
				if(seat==25 || seat== 16|| seat==13) {
					throw new InvalidTicketException("Already booked seats");
				}else {
					System.out.println("Ticket Booked successfully");
				}
			}else {
				throw new InvalidTicketException("Invalid seat number");
			}
		}catch(InvalidTicketException e) {
			System.out.println(e.getMessage());
		}
	}
}