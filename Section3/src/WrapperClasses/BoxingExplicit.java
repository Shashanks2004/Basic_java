package WrapperClasses;

public class BoxingExplicit {
	public static void main(String[] args) {
		byte b1=10;
		Byte b2= Byte.valueOf(b1);
		System.out.println(b1 + " "+ b2);
		
		int i1=32;
		Integer i2= Integer.valueOf(i1);
		System.out.println(i1 + " "+ i2);
		
		char c1='x';
		Character c2= Character.valueOf(c1);
		System.out.println(c1 + " "+ c2);
		
		boolean bb1=true;
		Boolean bb2= Boolean.valueOf(bb1);
		System.out.println(bb1 + " "+ bb2);
	}
}
