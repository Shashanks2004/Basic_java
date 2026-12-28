package Collections.Lists.ArrayLists;

import java.util.*;

public class Remove_index_object {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(17);
		a.add(10);
		a.add(67);
		a.add(69);
		a.add("Java");
		a.add(69.99);
		System.out.println(a);
		a.remove(5);
		System.out.println(a);
		Object obj = "Java";
		a.remove(obj);
		System.out.println(a);
	}
}
