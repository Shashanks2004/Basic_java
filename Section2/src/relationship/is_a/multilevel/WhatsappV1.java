package relationship.is_a.multilevel;

public class WhatsappV1 {
	String name;

	public WhatsappV1(String name) {
		super();
		this.name = name;
	}
	public void chat() {
		System.out.println(name+" is chatting");
	}
}
