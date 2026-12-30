package Map.TreeMap;

import java.util.*;
import java.util.Map.Entry;

public class Test1 {
	public static void main(String[] args) {
		Map<Integer,String> h = new TreeMap<>();
		h.put(214, "Smith");
		h.put(23, "Laila");
		h.put(65, "Sheela");
		Set<Entry<Integer,String>> entries = h.entrySet();
		for(Map.Entry<Integer, String> ele : entries)
			System.out.println(ele);
	}
}
