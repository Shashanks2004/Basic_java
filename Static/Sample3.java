class Sample3 
{
	static int a;
	static
	{
		System.out.println(a);
		a=12;
	}
	public static void main(String[] args)
	{
		System.out.println(a);
	}
}
