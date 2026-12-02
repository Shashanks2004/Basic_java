class B 
{
	static int b;
	static {
		System.out.println("SIB-B");
	}
	public static void main(String[] args) 
	{
		System.out.println(b);
		System.out.println(A.a);
	}
}
