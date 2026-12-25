package CustomExceptions;

import java.util.Scanner;

public class CheckAge {
	public static void main(String[] args) {
		try {
			System.out.println("Enter age");
			int age = new Scanner(System.in).nextInt();
			if(age>=18) {
				System.out.println("Eligible to vote");
			}else {
				throw new InvalidAgeException("Age should be greater than or equal to 18");
			}
		}catch(InvalidAgeException e) {
			System.out.println(e.getMessage());
		}
	}
}
