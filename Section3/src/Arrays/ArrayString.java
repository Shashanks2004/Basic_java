package Arrays;

import java.util.Scanner;

public class ArrayString {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter array size");
		int size = s.nextInt();
		String a[] = new String[size];
		System.out.println("Enter array elements");
		for(int i=0;i<a.length;i++) {
			 a[i]=s.next();
		}
		for(String ele:a) {
			System.out.println(ele);
		}
	}
}
