package WrapperClasses;

public class BooleanTypes {
	public static void main(String[] args) {
		boolean b1 = Boolean.parseBoolean("true");
		System.out.println(b1);
		
		boolean b2 = Boolean.parseBoolean("tRuE");
		System.out.println(b2);
		
		boolean b3 = Boolean.parseBoolean("false");
		System.out.println(b3);
		
		boolean b4 = Boolean.parseBoolean("java");
		System.out.println(b4);
	}
}
