package CustomExceptions;

public class FinallyOne {
	public static void main(String[] args) {
		try {
			System.out.println(19/0);
		}finally {
			System.out.println("main end");
		}
	}
}
