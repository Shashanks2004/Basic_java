package relationship.is_a.typecasting;

class App {
	String username,password;

	public App(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
	
}

class Facebook extends App{
	int noOfPosts,noOfFollowers,noOfFollowings;

	public Facebook(String username, String password, int noOfPosts, int noOfFollowers, int noOfFollowings) {
		super(username, password);
		this.noOfPosts = noOfPosts;
		this.noOfFollowers = noOfFollowers;
		this.noOfFollowings = noOfFollowings;
	}
	
	
}

class Zomato extends App{
	String address;
	double walletCash;
	long phNo;
	
	public Zomato(String username, String password, String address, double walletCash, long phNo) {
		super(username, password);
		this.address = address;
		this.walletCash = walletCash;
		this.phNo = phNo;
	}
	
}


public class InstanceOfhierarchy {
	
	public static void display(App a) {
		System.out.println("UserName : "+a.username);
		System.out.println("Password : "+a.password);
		if(a instanceof Facebook) {
			Facebook f = (Facebook)a;
			System.out.println("No of Post : "+f.noOfPosts);
			System.out.println("No of Followers : "+f.noOfFollowers);
			System.out.println("No of Followings : "+f.noOfFollowings);
		}else if(a instanceof Zomato) {
			Zomato z = (Zomato)a;
			System.out.println("Address : "+z.address);
			System.out.println("Wallet cash : "+z.walletCash);
			System.out.println("Ph no : "+z.phNo);
		}
		System.out.println("----------------------");
	}
	public static void main(String[] args) {
		App f = new Facebook("Adil","Adil@123",5,899,899);
		display(f);
		App z = new Zomato("Akash","Akash@123","Bangalore",7956.99,9876846513l);
		display(z);
	}
}
