package relationship.is_a.typecasting;

class Application2 {
	String username,password,email;

	public Application2(String username, String password, String email) {
		super();// points object class non parameterized constructor
		this.username = username;
		this.password = password;
		this.email = email;
	}
	
}

class Instgram2 extends Application2{
	int noOfPosts, noOfFollowers, noOfFollowing;

	public Instgram2(String username, String password, String email, int noOfPosts, int noOfFollowers,
			int noOfFollowing) {
		super(username, password, email);
		this.noOfPosts = noOfPosts;
		this.noOfFollowers = noOfFollowers;
		this.noOfFollowing = noOfFollowing;
	}
	
}
public class ClassCastException {
	public static void main(String[] args) {
		Application2 i1 = new Application2("Shank", "Shank@123", "shank@gmail.com");
		System.out.println("UserName : "+i1.username);
		System.out.println("Password : "+i1.password);
		System.out.println("Email : "+i1.email);
//		Instgram1 in = (Instgram1)i1; // Down casting
                                      //ClassCastException.java:33
	}
}
