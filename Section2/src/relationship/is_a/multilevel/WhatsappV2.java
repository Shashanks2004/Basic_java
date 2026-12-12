package relationship.is_a.multilevel;

public class WhatsappV2 extends WhatsappV1{

	public WhatsappV2(String name) {
		super(name);
	}
	
	public void voiceCall() {
		System.out.println(name+" is in voice call");
	}
	
	public void videoCall() {
		System.out.println(name+" is in video call");
	}
}
