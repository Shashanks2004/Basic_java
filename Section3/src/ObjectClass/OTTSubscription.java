package ObjectClass;

class OTT{
	int id;
	String pname,uname,validity;
	
	public OTT(int id, String pname, String uname, String valididty) {
		super();
		this.id = id;
		this.pname = pname;
		this.uname = uname;
		this.validity = validity;
	}

	@Override
	public String toString() {
		return "Subscription id : " +id+"\n"+ "Name : "+uname+"\n"+"Plan name : "+pname+"\n"+"validity : "+validity+"\n";  
	}
	
	@Override
	public boolean equals(Object o) {
		OTT a = (OTT)o;
		return this.id==a.id;
	}
	
}

public class OTTSubscription {
	public static void main(String[] args) {
		OTT a1 = new OTT(123,"Abhi","Abhi@123","01-12");
		OTT a2 = new OTT(123,"Abhi","Abhi@231","10-12");
		OTT a3 = new OTT(456,"Akash","Akash@123","15-12");
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a1.equals(a3));
		System.out.println(a1.equals(a2));
	}
}
