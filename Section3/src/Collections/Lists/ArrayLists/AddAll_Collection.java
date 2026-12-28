package Collections.Lists.ArrayLists;

import java.util.*;

public class AddAll_Collection {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(17);
		a.add(10);
		a.add(67);
		a.add(69);
		a.add("Java");
		a.add(69.99);
		System.out.println(a);
		ArrayList a1 = new ArrayList();
		a1.add(37);
		a1.add(19);
		a1.add(100);
		System.out.println(a1);
		a.addAll(a1);
		System.out.println(a);
	}
}
