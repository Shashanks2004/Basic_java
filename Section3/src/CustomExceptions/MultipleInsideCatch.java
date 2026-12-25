package CustomExceptions;

public class MultipleInsideCatch {
	public static void main(String[] args) {
		try {
			System.out.println(19/0);
		}catch(NullPointerException | ClassCastException | ArithmeticException e) {
			System.out.println(e.getMessage());
		}finally {
			System.out.println("main end");
		}
	}
}
