package relationship.is_a.single;

public class Instgram extends Application{
	int noOfPosts, noOfFollowers, noOfFollowing;

	public Instgram(String username, String password, String email, int noOfPosts, int noOfFollowers,
			int noOfFollowing) {
		super(username, password, email);
		this.noOfPosts = noOfPosts;
		this.noOfFollowers = noOfFollowers;
		this.noOfFollowing = noOfFollowing;
	}
	
}
