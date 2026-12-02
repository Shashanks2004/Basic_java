class Sample6 
{
	static int a;
	static{
		System.out.println(a);
		int a = 50;
		System.out.println(a);
	}
	public static void main(String[] args)
	{
		System.out.println(a);
	}
}
