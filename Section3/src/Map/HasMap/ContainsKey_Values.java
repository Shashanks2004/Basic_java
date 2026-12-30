package Map.HasMap;

import java.util.HashMap;

public class ContainsKey_Values {
	public static void main(String[] args) {
		HashMap<Integer,String> h = new HashMap<>();
		h.put(214,"Smith");
		h.put(65,"Sheela");
		h.put(12,"Scott");
		h.put(87,"Laila");
		System.out.println(h);
		System.out.println(h.containsKey(12));
		System.out.println(h.containsKey(99));
		System.out.println(h.containsValue("Smith"));
		System.out.println(h.containsValue("Abhi"));
		System.out.println(h.remove(214));
		System.out.println(h);
		System.out.println(h.get(12));
		System.out.println(h.get(99));
		h.clear();
		System.out.println(h);
		
	}
}
