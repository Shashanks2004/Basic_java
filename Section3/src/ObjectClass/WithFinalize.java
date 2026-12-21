package ObjectClass;

public class WithFinalize {
	
	@Override
	protected void finalize() {
		System.out.println("GC called finalize()");
	}
	
	public static void main(String[] args) {
		new WithFinalize();
		System.gc();
	}
}
