package Exceptions;

public class AIOOBE {
	public static void main(String[] args) {
		try {
			int a[] = {1,5,1};
			System.out.println(a[0]);
			System.out.println(a[1]);
			System.out.println(a[12]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}
}