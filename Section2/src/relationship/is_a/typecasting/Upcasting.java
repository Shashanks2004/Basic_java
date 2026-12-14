package relationship.is_a.typecasting;

class Application {
	String username,password,email;

	public Application(String username, String password, String email) {
		super();// points object class non parameterized constructor
		this.username = username;
		this.password = password;
		this.email = email;
	}
	
}

class Instgram extends Application{
	int noOfPosts, noOfFollowers, noOfFollowing;

	public Instgram(String username, String password, String email, int noOfPosts, int noOfFollowers,
			int noOfFollowing) {
		super(username, password, email);
		this.noOfPosts = noOfPosts;
		this.noOfFollowers = noOfFollowers;
		this.noOfFollowing = noOfFollowing;
	}
	
}

public class Upcasting {
	public static void main(String[] args) {
		Instgram i = new Instgram("Shank", "Shank@123", "shank@gmail.com", 2, 356, 256);
		Application a = i; // up casting
		System.out.println("UserName : "+a.username);
		System.out.println("Password : "+a.password);
		System.out.println("Email : "+a.email);
//		System.out.println("Post : "+a.noOfPosts); //java.lang.Error: Unresolved compilation problems
		System.out.println("Followers : "+i.noOfFollowers);
		System.out.println("Following : "+i.noOfFollowing);
	}
}
