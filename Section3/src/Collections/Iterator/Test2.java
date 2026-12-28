package Collections.Iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class Test2 {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(67);
		a.add(17);
		a.add(10);
		Iterator i = a.iterator();
		System.out.println(i.next());
		System.out.println(i.next());
		System.out.println(i.next());
	}
}