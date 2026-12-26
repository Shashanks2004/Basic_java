package Arrays.TwoD;

public class TwoDBasic {
	public static void main(String[] args) {
		String a[][] = {{"Smith","Amith"},{"Arathi","Bharathi"}};
		for(int i = 0;i<a.length;i++) {
			for(int j = 0;j<a[i].length;j++) {
				System.out.print(a[i][j]+"\t");
			}
			System.out.println();
		}
	}
}
