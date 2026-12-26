package Arrays.TwoD;

import java.util.Scanner;

public class TwoDBasicNew {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter size");
		int size = s.nextInt();
		String school[][]=new String[size][size];
		
		for(int i = 0;i<school.length;i++) {
			for(int j = 0;j<school[i].length;j++) {
				System.out.println("Enter class "+(i+1)+" name "+(j+1));
				school[i][j]=s.next();
			}
		}
		
		for(String classroom[]:school) {
			for(String names:classroom) {
				System.out.print(names+"\t");
			}
			System.out.println();
		}
	}
}
