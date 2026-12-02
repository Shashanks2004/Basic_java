class H 
{
	static int h;
	static{
		System.out.println(h);
		int h=123;
		System.out.println(h);
	}
	public static void test() 
	{
		System.out.println("This is H test()");
		G.test();
	}
}
