package encapsulation;

public class MainBankAccount {
	public static void main(String[] args) {
		BankAccount b = new BankAccount(1000);
		System.out.println(b.getAccno());
		System.out.println(b.getBalance());
		b.deposit(25000);
		b.withdraw(12000);
	}
}
