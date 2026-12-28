package Collections.Iterator;

import java.util.*;

public class Has_Previous {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(67);
		a.add(17);
		a.add(10);
		ListIterator i = a.listIterator(a.size());
		while (i.hasPrevious()) {
			System.out.println(i.previous());
		}
	}
}