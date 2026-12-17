class Employeeee
{
	int id;
	String name, department;
	double salary;
	
	Employeeee(){
		System.out.println("Employee database");
	}
	
	Employeeee(int id ,String name){
		this.name=name;
		this.id=id;
	}
	
	Employeeee(int id, String name, double salary){
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	Employeeee(int id, String name, double salary, String department){
		this.id=id;
		this.name=name;
		this.salary=salary;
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
		Employeeee e1= new Employeeee();
		e1.display();
		Employeeee e2= new Employeeee(123,"smith");
		e2.display();
		Employeeee e3= new Employeeee(147,"jordan",112242.45);
		e3.display();
		Employeeee e4= new Employeeee(159,"James",123455.69,"Testing");
		e4.display();
	}
}
