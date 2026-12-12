package relationship.is_a.single;

public class TestApplication {
	public static void main(String[] args) {
		Instgram i = new Instgram("Shank", "Shank@123", "shank@gmail.com", 2, 356, 256);
		System.out.println("UserName : "+i.username);
		System.out.println("Password : "+i.password);
		System.out.println("Email : "+i.email);
		System.out.println("Post : "+i.noOfPosts);
		System.out.println("Followers : "+i.noOfFollowers);
		System.out.println("Following : "+i.noOfFollowing);
	}
}
