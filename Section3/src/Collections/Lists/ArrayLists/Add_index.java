package Collections.Lists.ArrayLists;

import java.util.*;

public class Add_index {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(17);
		a.add(10);
		a.add(67);
		a.add(69);
		a.add("Java");
		a.add(69.99);
		System.out.println(a);
		a.add(3, 77);
		System.out.println(a);
	}
}
