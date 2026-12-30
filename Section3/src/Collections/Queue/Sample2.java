package Collections.Queue;

import java.util.PriorityQueue;

public class Sample2 {
	public static void main(String[] args) {
		PriorityQueue<Integer> q = new PriorityQueue<>();
		q.add(23);
		q.add(45);
		q.add(12);
		q.add(67);
		q.add(31);
		q.add(22);
		System.out.println(q);
	}
}
