class Sample4 
{
	static int a;
	static
	{
		System.out.println(a);
		a=12;
	}
	static
	{
		System.out.println(a);
		a=12+23;
	}
	public static void main(String[] args)
	{
		System.out.println(a);
	}
}
