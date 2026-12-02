class I 
{
	static int i;
	static{
		System.out.println("SIB-I");
	}
	public static void main(String[] args) 
	{
		System.out.println(i);
		System.out.println(H.h);
		H.test();
		G.test();
	}
}
