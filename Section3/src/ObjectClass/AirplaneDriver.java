package ObjectClass;


class Airplane{
	int ticketId;
	String pname,destination;
	long phNo;
	
	public Airplane(int ticketId, String pname, String destination, long phNo) {
		super();
		this.ticketId = ticketId;
		this.pname = pname;
		this.destination = destination;
		this.phNo = phNo;
	}
	
	@Override
	public String toString() {
		return "TicketId : " + ticketId+"\n"+ "Name : "+pname+"\n"+"Destination : "+destination+"\n"+"Phno : "+phNo+"\n";  
	}
	
	@Override
	public boolean equals(Object o) {
		Airplane a = (Airplane)o;
		return this.ticketId==a.ticketId;
	}
	
}

public class AirplaneDriver {
	public static void main(String[] args) {
		Airplane a1 = new Airplane(123,"Abhi","NY",1478523691l);
		Airplane a2 = new Airplane(123,"Abhi","NY",1478523691l);
		Airplane a3 = new Airplane(456,"Akash","NZ",1234567890l);
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a1.equals(a3));
		System.out.println(a1.equals(a2));
		
	}
}
