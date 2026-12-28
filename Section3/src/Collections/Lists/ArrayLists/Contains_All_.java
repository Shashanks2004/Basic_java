package Collections.Lists.ArrayLists;

import java.util.*;

public class Contains_All_ {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(17);
		a.add(10);
		a.add(67);
		a.add(69);
		a.add("Java");
		a.add(69.99);
		System.out.println(a);
		System.out.println(a.contains(17));
		System.out.println(a.contains(72));
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(17);
		System.out.println(a1);
		System.out.println(a1.containsAll(a));
		System.out.println(a.containsAll(a1));
	}
}
