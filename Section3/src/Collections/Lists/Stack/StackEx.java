package Collections.Lists.Stack;

import java.util.*;

public class StackEx {
	public static void main(String[] args) {
		Stack<String>l = new Stack<String>();
		l.add("Splender");
		l.push("Himalayan");
		l.add("X-streme");
		l.push("RX-100");
		
		System.out.println(l);
		System.out.println(l.pop());
		System.out.println(l);
		System.out.println(l.peek());
		System.out.println(l);
	}
}
