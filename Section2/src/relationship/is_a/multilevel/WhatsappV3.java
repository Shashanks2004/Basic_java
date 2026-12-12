package relationship.is_a.multilevel;

public class WhatsappV3 extends WhatsappV2 {

	public WhatsappV3(String name) {
		super(name);
	}
	
	public void status() {
		System.out.println(name+" is uploading status");
	}

}
