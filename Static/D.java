class D 
{
	static int d;
	static {
		System.out.println("SIB-D");
		d=12;
	}
	public static void main(String[] args) 
	{
		System.out.println(d);
		System.out.println(C.c);
	}
}
