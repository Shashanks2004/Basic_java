class F 
{
	static int f;
	static{
		System.out.println("SIB-F");
	}
	public static void main(String[] args) 
	{
		System.out.println(f);
		System.out.println(E.e);
		E.test();
	}
}
