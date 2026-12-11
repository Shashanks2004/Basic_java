package relationship.has;

public class TestCar {
	public static void main(String[] args) {
		Car car = new Car("BMW",1000000, "Black", 2300, 15.6,"Petrol" );
		System.out.println("Brand : "+car.brand );
		System.out.println("Price : "+car.price );
		System.out.println("colour : "+car.colour );
		System.out.println("HP : "+car.engine.hp );
		System.out.println("Mileage : "+car.engine.mileage );
		System.out.println("FuelType : "+car.engine.fuelType );
	}
	
}
