package Interface;

public interface Sample3 {
    public static final int a=59;
    
    public abstract void test1(); 
    
	public static void test2() {
		System.out.println(a);
	}
}

interface MainSample extends Sample3{
	
	public static void main(String[] args) {
		System.out.println(a);
//		test2();  CTE: static methods cannot be inherited
	}
}

