package Map.HasMap;

import java.util.*;
import java.util.Map.Entry;

public class Collection_MapTogether {
	public static void main(String[] args) {
		HashMap<Integer,String> h = new HashMap<>();
		h.put(214,"Smith");
		h.put(65,"Sheela");
		h.put(12,"Scott");
		h.put(87,"Laila");
		Collection<String> values = h.values();
		System.out.println(values);
		Set<Integer> keys = h.keySet();
		System.out.println(keys);
		Set<Entry<Integer,String>> entries = h.entrySet();
		for(Map.Entry<Integer, String>entry:entries)
			System.out.println(entry);
	}
}
