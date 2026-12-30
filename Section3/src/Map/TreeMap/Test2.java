package Map.TreeMap;

import java.util.*;
import java.util.Map.Entry;

class Sort implements Comparator<Integer>{

	@Override
	public int compare(Integer o1, Integer o2) {
		return -o1.compareTo(o2);
	}
	
}

public class Test2 {
	public static void main(String[] args) {
		Map<Integer,String> h = new TreeMap<>(new Sort());
		h.put(214, "Smith");
		h.put(23, "Laila");
		h.put(65, "Sheela");
		Set<Entry<Integer,String>> entries = h.entrySet();
		for(Map.Entry<Integer, String> ele : entries)
			System.out.println(ele);
	}
}
