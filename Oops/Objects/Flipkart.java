class Flipkart 
{
	int noOfOders;
	long password, mobNo;
	double walletCash;
	String userName;
	public static void main(String[] args) 
	{
		Flipkart f1 =new Flipkart();
		f1.password=159753462l;
		f1.userName="ABC";
		f1.mobNo=7894561230l;
		f1.noOfOders=5;
		f1.walletCash=0.0;
		System.out.println("password is : "+f1.password);
		System.out.println("userName is : "+f1.userName);
		System.out.println("mobNo is : "+f1.mobNo);
		System.out.println("noOfOders is : "+f1.noOfOders);
		System.out.println("walletCash is : "+f1.walletCash);
		Flipkart f2 =new Flipkart();
		f2.password=123456789l;
		f2.userName="DEF";
		f2.mobNo=123456789l;
		f2.noOfOders=15;
		f2.walletCash=15.69;
		System.out.println("password is : "+f2.password);
		System.out.println("userName is : "+f2.userName);
		System.out.println("mobNo is : "+f2.mobNo);
		System.out.println("noOfOders is : "+f2.noOfOders);
		System.out.println("walletCash is : "+f2.walletCash);
	}
}