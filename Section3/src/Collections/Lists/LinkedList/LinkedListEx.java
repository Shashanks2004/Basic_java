package Collections.Lists.LinkedList;

import java.util.*;

public class LinkedListEx {
	public static void main(String[] args) {
		LinkedList<Integer>l = new LinkedList<>();
		l.add(45);
		l.add(65);
		l.add(12);
		l.add(11);
		System.out.println(l);
		l.add(3, 15);
		System.out.println(l);
	}
}
