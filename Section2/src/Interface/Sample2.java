package Interface;

public interface Sample2 {
    public static final int a=59;
    
    public void test1(); // by default abstract method bcoz it is inside interface where interface is a abstract and it has only abstract methods and static methods
	
	public static void main(String[] args) {
		System.out.println(a);
	}
}
