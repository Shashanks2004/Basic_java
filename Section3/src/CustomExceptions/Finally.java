package CustomExceptions;

public class Finally {
	public static void main(String[] args) {
		try {
			System.out.println("main start");
		}catch(Exception e) {
			System.out.println("From exception block");
		}finally {
			System.out.println("main end");
		}
	}
}
