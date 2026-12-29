package Collections.Set.TreeSet;

import java.util.Comparator;
import java.util.TreeSet;

class Order{
	Integer id;
	String address;
	Double amt;
	int pincode;
	
	public Order(Integer id, String address, Double amt, int pincode) {
		super();
		this.id = id;
		this.address = address;
		this.amt = amt;
		this.pincode = pincode;
	}

	@Override
	public String toString() {
		return "id=" + id + ", address=" + address + ", amt=" + amt + ", pincode=" + pincode;
	}
	
}

class OrderSort implements Comparator<Order>{

	@Override
	public int compare(Order o1, Order o2) {
		return -o1.amt.compareTo(o2.amt);
	}
	
}

public class TreeOrder {
	public static void main(String[] args) {
		Comparator<Order> c = new OrderSort();
		TreeSet<Order> t = new TreeSet(c);
		t.add(new Order(112,"Srinagar",456.23,560050));
		t.add(new Order(127,"Chamrajpet",699.2,560026));
		t.add(new Order(142,"Rajajinagar",3549.69,560018));
		t.add(new Order(196,"GiriNagar",340.56,560050));
		
		for(Order m : t) {
			System.out.println(m);
		}
	}
}
