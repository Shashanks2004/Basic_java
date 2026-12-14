package relationship.is_a.hierarchieal;

public class TestApp {
	public static void main(String[] args) {
		Facebook f = new Facebook("Adil","Adil@123",5,899,899);
		Zomato z = new Zomato("Akash","Akash@123","Bangalore",7956.99,9876846513l);
		System.out.println("UserName : "+f.username);
		System.out.println("Password : "+f.password);
		System.out.println("No of Post : "+f.noOfPosts);
		System.out.println("No of Followers : "+f.noOfFollowers);
		System.out.println("No of Followings : "+f.noOfFollowings);
		System.out.println();
		System.out.println("UserName : "+z.username);
		System.out.println("Password : "+z.password);
		System.out.println("Address : "+z.address);
		System.out.println("Wallet cash : "+z.walletCash);
		System.out.println("Ph no : "+z.phNo);
	}
}
