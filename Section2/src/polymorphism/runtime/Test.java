package polymorphism.runtime;

class Father{
	public void study() {
		System.out.println("MBBS");
	}
}

class Child extends Father{
	public void study() {
		System.out.println("BTech");
	}
}

public class Test {
	public static void main(String[] args) {
		Child c = new Child ();
		c.study();
	}
}
