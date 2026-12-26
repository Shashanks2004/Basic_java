package Arrays;

import java.util.Scanner;

public class ArrayInt {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter array size");
		int size = s.nextInt();
		int a[] = new int[size];
		System.out.println("Enter array elements");
		for(int i=0;i<a.length;i++) {
			 a[i]=s.nextInt();
		}
		
		for(int ele:a) {
			System.out.println(ele);
		}
	}
}
