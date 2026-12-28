package Collections.Iterator;

import java.util.ArrayList;
import java.util.ListIterator;

public class Forward_Backward {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(67);
		a.add(17);
		a.add(10);
		ListIterator i = a.listIterator();
		
		while (i.hasNext()) {
			System.out.println(i.next());
		}
	    System.out.println("-------------");
		while (i.hasPrevious()) {
			System.out.println(i.previous());
		}
	}
}
