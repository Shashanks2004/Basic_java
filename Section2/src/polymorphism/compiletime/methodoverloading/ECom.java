package polymorphism.compiletime.methodoverloading;

public class ECom {
	public void addToCart(String name) {
		System.out.println("Item added to card by name");
	}
	
	public void addToCart(String name,int quantity) {
		System.out.println("Item added to cart by name & quantity");
	}
	
	public static void main(String[] args) {
		ECom e = new ECom();
		e.addToCart("Iphone");
		e.addToCart("Iphone", 1);
	}
}
