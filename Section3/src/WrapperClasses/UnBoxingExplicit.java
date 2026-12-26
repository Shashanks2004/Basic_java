package WrapperClasses;

public class UnBoxingExplicit {
	public static void main(String[] args) {
		Byte b1=10;
		byte b2= b1.byteValue();
		System.out.println(b1 + " "+ b2);
		
		Integer i1=32;
		int i2= i1.intValue();
		System.out.println(i1 + " "+ i2);
		
		Character c1='x';
		char c2= c1.charValue();
		System.out.println(c1 + " "+ c2);
		
		Boolean bb1=true;
		boolean bb2= bb1.booleanValue();
		System.out.println(bb1 + " "+ bb2);
	}
}
