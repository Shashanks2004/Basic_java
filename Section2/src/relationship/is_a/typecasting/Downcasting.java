package relationship.is_a.typecasting;

class Application1 {
	String username,password,email;

	public Application1(String username, String password, String email) {
		super();// points object class non parameterized constructor
		this.username = username;
		this.password = password;
		this.email = email;
	}
	
}

class Instgram1 extends Application1{
	int noOfPosts, noOfFollowers, noOfFollowing;

	public Instgram1(String username, String password, String email, int noOfPosts, int noOfFollowers,
			int noOfFollowing) {
		super(username, password, email);
		this.noOfPosts = noOfPosts;
		this.noOfFollowers = noOfFollowers;
		this.noOfFollowing = noOfFollowing;
	}
	
}

public class Downcasting {
	public static void main(String[] args) {
		Instgram1 i1 = new Instgram1("Shank", "Shank@123", "shank@gmail.com", 2, 356, 256);
		Application1 a1 = i1; // up casting
		System.out.println("UserName : "+a1.username);
		System.out.println("Password : "+a1.password);
		System.out.println("Email : "+a1.email);
		Instgram1 in = (Instgram1)a1; // Down casting
//		System.out.println("Post : "+a.noOfPosts); //java.lang.Error: Unresolved compilation problems
		System.out.println("Post : "+in.noOfPosts);
		System.out.println("Followers : "+in.noOfFollowers);
		System.out.println("Following : "+in.noOfFollowing);
	}
}
