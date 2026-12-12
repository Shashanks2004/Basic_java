package relationship.is_a.multilevel;

public class WhatsappV4 extends WhatsappV3{

	public WhatsappV4(String name) {
		super(name);
	}
	
	public void payment() {
		System.out.println(name+" is initiating payment");
	}

}
