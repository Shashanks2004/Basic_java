package Arrays.Opertions;

public class Max {
	public static void main(String[] args) {
		int a[]= {7,6,9,65,12,45};
		int max=a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
		}
		System.out.println(max);
	}
}
