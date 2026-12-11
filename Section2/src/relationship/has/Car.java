package relationship.has;

public class Car {
	String brand;
	double price;
	String colour;
	Engine engine;
	public Car(String brand, double price, String colour, int hp,double mileage,String fuelType) {
		this.brand = brand;
		this.price = price;
		this.colour = colour;
		engine = new Engine ( hp, mileage, fuelType); 
	}
	
}
