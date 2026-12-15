package polymorphism.compiletime.methodoverloading;

public class Login {
	public void login(String username, String password) {
		System.out.println("login success through username & password");
	}
	
	public void login(long phno, String password) {
		System.out.println("login success through mobile no & password");
	}
	
	public void login(long phno, int otp) {
		System.out.println("login success through mobile no & otp");
	}
	
	public static void main(String[] args) {
		Login l = new Login();
		l.login(7989456512l, 123456);
		l.login("Admin", "123456");
	}
}
