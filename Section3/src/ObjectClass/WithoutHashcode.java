package ObjectClass;

public class WithoutHashcode {
	public static void main(String[] args) {
		WithoutHashcode w  = new WithoutHashcode();
		System.out.println(w.hashCode());
		WithoutHashcode w1  = new WithoutHashcode();
		System.out.println(w1.hashCode());
	}
}
