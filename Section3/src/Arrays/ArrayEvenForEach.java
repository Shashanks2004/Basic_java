package Arrays;

public class ArrayEvenForEach {
	public static void main(String[] args) {
		int a[] = {1,2,3,4,5,6};
		for(int ele:a) {
			if(ele%2==0)
			   System.out.println(ele);
		}
	}
}
