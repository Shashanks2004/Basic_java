package Collections.Queue;

import java.util.*;
public class Sample1 {
	public static void main(String[] args) {
		Queue<Integer> q = new PriorityQueue<>();
		q.add(12);
		q.add(23);
		q.add(45);
		q.add(67);
		System.out.println(q);
	}
}
