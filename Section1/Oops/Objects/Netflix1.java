class Netflix1
{
	int id;
	String name;
	String device;
	
	Netflix1(){
		System.out.println("Object created");
	}
	
	Netflix1(int id, String name, String device){
		this.id=id;
		this.name=name;
		this.device=device;
	}
	
	public void display(){
		System.out.println("id is :"+id);
		System.out.println("name is : "+name);
		System.out.println("device is : "+device);
	}
	
	public static void main(String[] args) 
	{
		Netflix1 n1= new Netflix1();
		Netflix1 n2= new Netflix1(112,"smith","Phone");
		System.out.println(n1);
		System.out.println(n2);
		n1.display();
		n2.display();
	}
}
