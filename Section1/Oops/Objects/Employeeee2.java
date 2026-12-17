class Employeeee2
{
	int id;
	String name, department;
	double salary;
	
	Employeeee2(int id){
		this.id=id;
	}
	
	Employeeee2(int id ,String name){
		this(id);
		this.name=name;
	}
	
	Employeeee2(int id, String name, double salary){
		this(id,name);
		this.salary=salary;
	}
	
	Employeeee2(int id, String name, double salary, String department){
		this(id,name,salary);
		this.department=department;
	}
	
	public void display(){
		System.out.println("id is :"+id);
		System.out.println("name is : "+name);
		System.out.println("salary is : "+salary);
		System.out.println("department is : "+department);
	}
	
	public static void main(String[] args) 
	{
		System.out.println("Object 1");
		Employeeee2 e1= new Employeeee2(123);
		e1.display();
		System.out.println();
		System.out.println("Object 2");
		Employeeee2 e2= new Employeeee2(123,"smith");
		e2.display();
		System.out.println();
		System.out.println("Object 3");
		Employeeee2 e3= new Employeeee2(147,"jordan",112242.45);
		e3.display();
		System.out.println();
		System.out.println("Object 4");
		Employeeee2 e4= new Employeeee2(159,"James",123455.69,"Testing");
		e4.display();
	}
}
