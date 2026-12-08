package encapsulation;

public class BankAccount {
	private long accNo;
	private double balance;
	
	public BankAccount(double balance) {
		this.accNo=(long)(Math.random()*999999999l);
		this.balance=balance;
	}
	
	public double getBalance() {
		return balance;
	}
	public double getAccno() {
		return accNo;
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("Balance is : "+balance );
		}else {
			System.out.println("Invalid amount");
		}
	}
	
	public void withdraw(double amount) {
		if(amount>0 && amount<balance) {
			balance-=amount;
			System.out.println("Balance is : "+balance );
		}else {
			System.out.println("Invalid amount");
		}
	}
}
