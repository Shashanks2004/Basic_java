class Employee 
{
	int id;
	String name;
	double salary;
	public static void main(String[] args) 
	{
		Employee e1 =new Employee();
		e1.id=123;
		e1.name="ABC";
		e1.salary=85241.23;
		System.out.println("id is : "+e1.id);
		System.out.println("name is : "+e1.name);
		System.out.println("salary is : "+e1.salary);
		Employee e2 =new Employee();
		e2.id=466;
		e2.name="DEF";
		e2.salary=85000.23;
		System.out.println("id is : "+e2.id);
		System.out.println("name is : "+e2.name);
		System.out.println("salary is : "+e2.salary);
		Employee e3 =new Employee();
		e3.id=123;
		e3.name="ABC";
		e3.salary=85241.23;
		System.out.println("id is : "+e3.id);
		System.out.println("name is : "+e3.name);
		System.out.println("salary is : "+e3.salary);
	}
}
