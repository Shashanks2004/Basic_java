package ObjectClass;

class Bottle123{
	String brand, color;
	int price;
	
	Bottle123(String brand,int price, String color){
		this.brand=brand;
		this.price=price;
		this.color=color;
	}
	
	public boolean equals(Object o) {
		Bottle123 b = (Bottle123) o; 
		return this.price==b.price && this.brand.equals(b.brand) && this.color.equals(b.color);
	}
	
}

public class WithEquals {
	public static void main(String[] args) {
		Bottle123 b1 = new Bottle123("Cello",100,"Black");
		Bottle123 b2 = new Bottle123("Cello",100,"Black");
		System.out.println(b1.equals(b2));
	}
}
