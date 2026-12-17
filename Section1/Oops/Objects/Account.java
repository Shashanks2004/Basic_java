class Account 
{
	int accNo;
	String accHolderName, accType;
	double balance;
	public static void main(String[] args) 
	{
		Account a1 =new Account();
		a1.accNo=123456;
		a1.accHolderName="ABC";
		a1.accType="Savings";
		a1.balance=74523.22;
		System.out.println("accNo is : "+a1.accNo);
		System.out.println("accHolderName is : "+a1.accHolderName);
		System.out.println("accType is : "+a1.accType);
		System.out.println("balance is : "+a1.balance);
		Account a2 =new Account();
		a2.accNo=14562;
		a2.accHolderName="DEF";
		a2.accType="Business";
		a2.balance=98512.69;
		System.out.println("accNo is : "+a2.accNo);
		System.out.println("accHolderName is : "+a2.accHolderName);
		System.out.println("accType is : "+a2.accType);
		System.out.println("balance is : "+a2.balance);
	}
}