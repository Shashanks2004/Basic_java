package relationship.is_a.hierarchieal;

public class Facebook extends App{
	int noOfPosts,noOfFollowers,noOfFollowings;

	public Facebook(String username, String password, int noOfPosts, int noOfFollowers, int noOfFollowings) {
		super(username, password);
		this.noOfPosts = noOfPosts;
		this.noOfFollowers = noOfFollowers;
		this.noOfFollowings = noOfFollowings;
	}
	
	
}
