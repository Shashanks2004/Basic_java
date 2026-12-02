class Sample2 
{
	static int a,b;
	static
	{
		System.out.println("SIB-1");
	}
	static
	{
		System.out.println("SIB-3");
	}
	static
	{
		System.out.println("SIB-2");
	}
	public static void main(String[] args)
	{
		System.out.println(a);
		System.out.println(b);
		a=12;
		b=32;
		System.out.println(a);
		System.out.println(b);
	}
}
