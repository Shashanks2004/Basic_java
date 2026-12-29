package Collections.Lists.Vectors;

import java.util.*;

public class VectorExample {
	public static void main(String[] args) {
		List<String>l = new Vector<String>();
		l.add("Splender");
		l.add("Himalayan");
		l.add("X-streme");
		l.add("RX-100");
		
		// using index
		for(int i=0;i<l.size();i++) {
			System.out.println(l.get(i));
		}
		
		System.out.println("-------------");
		
		//using for each
		for(String ele : l) {
			System.out.println(ele);
		}
		System.out.println("-------------");
		
		//using iterator
		Iterator<String> i = l.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		System.out.println("-------------");
		
		//using iterator
		ListIterator<String> li = l.listIterator(l.size());
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		}
	}
}
