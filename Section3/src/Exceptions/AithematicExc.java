package Exceptions;

import java.util.Scanner;

public class AithematicExc {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Main start");
		System.out.println("Enter 2 number");
		int a = s.nextInt(), b= s.nextInt();
		try {
			System.out.println(a/b);
		}catch(ArithmeticException e) {
			System.out.println("Cannot divide by zero");
		}
		System.out.println("Main end");
	}
}
