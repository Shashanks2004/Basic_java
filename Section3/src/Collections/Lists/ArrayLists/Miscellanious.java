package Collections.Lists.ArrayLists;

import java.util.*;

public class Miscellanious {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		System.out.println(a.isEmpty());
		a.add(17);
		a.add(10);
		a.add(67);
		a.add(69);
		
		System.out.println(a.isEmpty());
		System.out.println(a.size());
		Object obj[] = a.toArray();
		System.out.println(Arrays.toString(obj));
		
	}
}
