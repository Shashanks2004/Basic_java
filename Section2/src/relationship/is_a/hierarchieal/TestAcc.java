package relationship.is_a.hierarchieal;

class Acc{
	long accno;
	String accHolderName,ifsc;
	double balance;
	
	public Acc(long accno, String accHolderName, String ifsc, double balance) {
		super();
		this.accno = accno;
		this.accHolderName = accHolderName;
		this.ifsc = ifsc;
		this.balance = balance;
	}
	
}

class HDFC extends Acc{

	public HDFC(long accno, String accHolderName, String ifsc, double balance) {
		super(accno, accHolderName, ifsc, balance);
	}
	
}

class SBI extends Acc{

	public SBI(long accno, String accHolderName, String ifsc, double balance) {
		super(accno, accHolderName, ifsc, balance);
	}
	
}
public class TestAcc {
	public static void main(String[] args) {
		HDFC h = new HDFC(7895446512l,"Smith","HDFC5006",79566.6);
		SBI s = new SBI(78951234512l,"johnny","SBI5006",5659.56);
		System.out.println("Accno : "+h.accno);
		System.out.println("Name : "+h.accHolderName);
		System.out.println("ifsc : "+h.ifsc);
		System.out.println("Balance : "+h.balance);
		System.out.println();
		System.out.println("Accno : "+s.accno);
		System.out.println("Name : "+s.accHolderName);
		System.out.println("ifsc : "+s.ifsc);
		System.out.println("Balance : "+s.balance);
	
	}
}
