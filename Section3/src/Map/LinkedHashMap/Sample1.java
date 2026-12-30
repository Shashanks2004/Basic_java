package Map.LinkedHashMap;

import java.util.*;
import java.util.Map.Entry;

public class Sample1 {
	public static void main(String[] args) {
		Map<Integer,String> h = new LinkedHashMap<>();
		h.put(214,"Smith");
		h.put(65,"Sheela");
		h.put(12,"Scott");
		h.put(87,"Laila");
		Set<Entry<Integer,String>> entries = h.entrySet();
		for(Map.Entry<Integer, String>entry:entries)
			System.out.println(entry);
	}
}
