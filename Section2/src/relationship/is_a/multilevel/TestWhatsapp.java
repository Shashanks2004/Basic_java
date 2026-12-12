package relationship.is_a.multilevel;

public class TestWhatsapp {
	public static void main(String[] args) {
		WhatsappV4 v4 = new WhatsappV4("Smith"); 
		v4.chat();
		v4.voiceCall();
		v4.videoCall();
		v4.status();
		v4.payment();
	}

}
