package relationship.has_a;

public class Mobile {
	String brand;
	double price;
	String model;
	int ram;
	int rom;
	SimCard sim;
	
	public Mobile(String brand, double price, String model, int ram, int rom) {
		this.brand = brand;
		this.price = price;
		this.model = model;
		this.ram = ram;
		this.rom = rom;
	}
	
	public void addSim(String network, long number) {
		sim=new SimCard(network, number);
	}
	

}
