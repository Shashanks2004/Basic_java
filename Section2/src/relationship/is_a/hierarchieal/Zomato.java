package relationship.is_a.hierarchieal;

public class Zomato extends App{
	String address;
	double walletCash;
	long phNo;
	
	public Zomato(String username, String password, String address, double walletCash, long phNo) {
		super(username, password);
		this.address = address;
		this.walletCash = walletCash;
		this.phNo = phNo;
	}
	
}
