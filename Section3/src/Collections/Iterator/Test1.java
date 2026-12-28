package Collections.Iterator;

import java.util.*;

public class Test1 {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(67);
		a.add(17);
		a.add(10);
		Iterator i = a.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
		}
	}
}
