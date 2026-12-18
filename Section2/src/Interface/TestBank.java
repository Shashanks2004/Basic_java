package Interface;

import java.util.Scanner;

interface Bank{
	public void rateOfIntrest();
}

class SBI implements Bank{
	
	@Override
	public void rateOfIntrest() {
		System.out.println("Rate of Intrest : 7.5%");
	}
	
}

class ICICI implements Bank{
	
	@Override
	public void rateOfIntrest() {
		System.out.println("Rate of Intrest : 6.5%");
	}
	
}

class HDFC implements Bank{
	
	@Override
	public void rateOfIntrest() {
		System.out.println("Rate of Intrest : 7.0%");
	}
	
}
public class TestBank {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter 1 for SBI");
		System.out.println("Enter 2 for ICICI");
		System.out.println("Enter 3 for HDFC");
		int choice=s.nextInt();
		Bank b = null;
		switch(choice) {
		case 1 : b = new SBI();
		         break;
		case 2 : b = new ICICI();
                 break;
		case 3 : b = new HDFC();
                 break;
	    default  : System.out.println("Invalid input ");
                 return;
		}
		b.rateOfIntrest();
	}
}


