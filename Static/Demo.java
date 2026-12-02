class Demo 
{
	static int a;
	static String b;
	public static void main(String[] args) 
	{
		System.out.println(a);
		System.out.println(b);
		Demo.a=20;
		Demo.b="ABC";
		System.out.println(a);
		System.out.println(b);
		System.out.println(Demo.a);
		System.out.println(Demo.b);
	}
}
