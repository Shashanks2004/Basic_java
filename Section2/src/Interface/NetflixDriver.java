package Interface;

interface Netflix{
	//before java 8 version 
	
	String name= "App";
	int num = 100;
	
	public void downloadContent();
	
	//After java 8 version
	
	public static void subscriptionDuration() {
		System.out.println("You can get the subscription");
	}
	
	default public void viewContent() {
		System.out.println("You can view the content on mobile");
	}
}

class Mobile implements Netflix{

	@Override
	public void downloadContent() {
		System.out.println("You can download the content on mobile");
	}
	
}

public class NetflixDriver {
	public static void main(String[] args) {
		Mobile m = new Mobile();
		System.out.println(m.name);
		System.err.println(m.num);
		m.downloadContent();
		Netflix.subscriptionDuration();
		m.viewContent();
	}
}
