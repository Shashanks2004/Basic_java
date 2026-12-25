package CustomExceptions;

public class MultipleTryCatch {
	public static void main(String[] args) {
		try {
			System.out.println(19/0);
		}catch(ClassCastException e) {
			System.out.println("from ClassCastException block");
		}catch(NullPointerException e) {
			System.out.println("from ClassCastException block");
		}catch(Exception e) {
			System.out.println("from Exception block");
		}
	}
}
