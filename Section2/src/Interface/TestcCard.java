package Interface;

import java.util.Scanner;

interface Card{
	public void amount(double amt);
}

class CreditCard implements Card{
	
	@Override
	public void amount(double amt) {
		System.out.println(amt + " amount withdrawn through Creditcard");
	}
	
}

class DebitCard implements Card{
	
	@Override
	public void amount(double amt) {
		System.out.println(amt + " amount withdrawn through Debitcard");
	}
	
}

public class TestcCard {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter 1 For Creditcard");
		System.out.println("Enter 2 for Debitcard");
		int choice=s.nextInt();
		Card c = null;
		switch(choice) {
		case 1 : c = new CreditCard();
		         break;
		case 2 : c = new DebitCard();
                 break;
	    default  : System.out.println("Invalid input ");
                 return;
		}
		System.out.println("Enter amount : ");
		double amt = s.nextDouble();
		c.amount(amt);
	}
}
