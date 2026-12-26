package Arrays.Opertions;

public class Min2 {
	public static void main(String[] args) {
		int a[]= {7,6,9,65,12,45};
		int min1=a[0], min2=a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i]<min1) {
				min2=min1;
				min1=a[i];
			}else if(a[i]<min2) {
				min2=a[i];
			}
		}
		System.out.println("Max1 "+min1+" "+"Max2 "+min2);
	}
}
