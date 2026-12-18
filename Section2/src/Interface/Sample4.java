package Interface;

 interface MainSample1 {
    public static final int a=59;
    
    public abstract void test1(); 
    
	public static void test2() {
		System.out.println(a);
	}
}

public class Sample4 implements MainSample1{
	
	@Override
	public void test1() {
		System.out.println("Hello");
	}
	
	public static void main(String[] args) {
		MainSample1 s = new Sample4();
		s.test1();
		System.out.println(a);
//		test2();  CTE: static methods cannot be inherited
	}
}
