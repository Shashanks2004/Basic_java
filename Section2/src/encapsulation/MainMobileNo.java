package encapsulation;

public class MainMobileNo {
	public static void main(String[] args) {
		MobileNo m = new MobileNo();
		m.setPhno(777777777l);
		m.setUserName("ZXCVBNM");
		System.out.println("phno is: "+m.getPhno());
		System.out.println("username is : "+m.getUserName());
	}
}
