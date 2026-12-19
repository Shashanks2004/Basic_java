package ObjectClass;

class Bottle{
	String brand, color;
	int price;
	
	Bottle(String brand,int price, String color){
		this.brand=brand;
		this.price=price;
		this.color=color;
	}
	
}

public class WithoutEquals {
	public static void main(String[] args) {
		Bottle b1 = new Bottle("Cello",100,"Black");
		Bottle b2 = new Bottle("Cello",200,"Black");
		System.out.println(b1.equals(b2));
	}
}
