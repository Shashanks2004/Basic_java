package polymorphism.compiletime.methodoverloading;

public class Addition {
	public static void add(int a, int b) {
		System.out.println("Sum : "+(a+b));
	}
	
	public static void add(int a, int b, int c) {
		System.out.println("Sum : "+(a+b+c));
	}
	
	public static void add(int a, int b, int c, int d) {
		System.out.println("Sum : "+(a+b+c+d));
	}
	
	public static void main(String[] args) {
		Addition a = new Addition();
		add(45,65);
		add(45,65,75);
		add(45,65,75,85);
		add(999,999);
	}
}
