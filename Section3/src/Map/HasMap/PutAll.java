package Map.HasMap;

import java.util.HashMap;

public class PutAll {
	public static void main(String[] args) {
		HashMap<Integer,String> h1 = new HashMap<>();
		h1.put(214,"Smith");
		h1.put(65,"Sheela");
		HashMap<Integer,String> h2 = new HashMap<>();
		h2.put(12,"Scott");
		h2.put(87,"Laila");
		System.out.println(h1);
		System.out.println(h2);
		h1.putAll(h2);
		System.out.println(h1);
	}
}
