package polymorphism.compiletime.methodoverloading;

public class Payment {
	public void pay(double cash) {
		System.out.println("Payment recieved through Cash");
	}
	
	public void pay(String upiId) {
		System.out.println("Payment recieved through Upi");
	}
	
	public void pay(long card,int pin) {
		System.out.println("Payment recieved through Card");
	}
	
	public static void main(String[] args) {
		Payment p = new Payment();
		p.pay(79856.66);
		p.pay("Admin@oksbi");
		p.pay(78945613l, 123456);
	}
}
