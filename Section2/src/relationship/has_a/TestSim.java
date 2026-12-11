package relationship.has_a;

public class TestSim {
	public static void main(String[] args) {
		Mobile mobile = new Mobile("Iphone",175000,"18 pro",8,256);
		System.out.println("Brand : "+mobile.brand );
		System.out.println("Price : "+mobile.model );
		System.out.println("Model : "+mobile.price );
		System.out.println("RAM : "+mobile.ram );
		System.out.println("ROM : "+mobile.rom);
		mobile.addSim("JIO", 7019885207l);
		System.out.println("Network: "+mobile.sim.network );
		System.out.println("Number : "+mobile.sim.number );
	}
}
