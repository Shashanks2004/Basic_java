package polymorphism.runtime.override;

class Father{
	public void study() {
		System.out.println("MBBS");
	}
}

class Child extends Father{
	@Override
	public void study() {
		System.out.println("BTech");
	}
}

public class Test {
	public static void main(String[] args) {
		Child c = new Child ();
		Father f = c;
		f.study();
	}
}