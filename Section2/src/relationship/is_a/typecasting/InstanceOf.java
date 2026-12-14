package relationship.is_a.typecasting;

class Application3 {
	String username,password,email;

	public Application3(String username, String password, String email) {
		super();// points object class non parameterized constructor
		this.username = username;
		this.password = password;
		this.email = email;
	}
	
}

class Instgram3 extends Application3{
	int noOfPosts, noOfFollowers, noOfFollowing;

	public Instgram3(String username, String password, String email, int noOfPosts, int noOfFollowers,
			int noOfFollowing) {
		super(username, password, email);
		this.noOfPosts = noOfPosts;
		this.noOfFollowers = noOfFollowers;
		this.noOfFollowing = noOfFollowing;
	}
 	
}
public class InstanceOf{
	public static void main(String[] args) {
		Application3 a = new Application3("Shank", "Shank@123", "shank@gmail.com");
		System.out.println(a instanceof Object);
		System.out.println(a instanceof Application3);
		System.out.println(a instanceof Instgram3);

	}
}
