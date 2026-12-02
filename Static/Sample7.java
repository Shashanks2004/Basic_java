class Sample7 
{
	static int a;
	static{
		System.out.println(a);
		int a = 5;
		Sample7.a=++a;
	}
	static{
		System.out.println(a);
		a++;
	}
	public static void main(String[] args)
	{
		System.out.println(a);
	}
}
