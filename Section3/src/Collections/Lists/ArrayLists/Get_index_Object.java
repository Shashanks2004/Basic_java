package Collections.Lists.ArrayLists;

import java.util.*;

public class Get_index_Object {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(17);
		a.add(10);
		a.add(67);
		a.add(69);
		System.out.println(a);
		System.out.println(a.indexOf(10));
		System.out.println(a.indexOf(69));
		
		for(int i = 0;i<a.size();i++) {
			System.out.print(a.get(i)+"\t");
		}
		System.out.println();
		
		for(Object obj : a) {
			System.out.print(obj+"\t");
		}
	}
}
