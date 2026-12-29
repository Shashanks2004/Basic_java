package Collections.Set.TreeSet;

import java.util.*;

class Mobile{
	Integer id;
	String name;
	Double price;
	
	public Mobile(Integer id, String name, Double price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}

	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", price=" + price ;
	}
	
}

class MobileSort implements Comparator<Mobile>{

	@Override
	public int compare(Mobile o1, Mobile o2) {
		return o1.name.compareTo(o2.name);
	}
	
}

public class TreeMobile {
	public static void main(String[] args) {
		Comparator<Mobile> c = new MobileSort();
		TreeSet<Mobile> t = new TreeSet(c);
		t.add(new Mobile(112,"Samsung",79855.9));
		t.add(new Mobile(127,"Redmi",45699.2));
		t.add(new Mobile(112,"Oneplus",35489.69));
		t.add(new Mobile(112,"Iphone",149000.23));
		
		for(Mobile m : t) {
			System.out.println(m);
		}
	}
}
