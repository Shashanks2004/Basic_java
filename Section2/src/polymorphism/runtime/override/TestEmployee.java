package polymorphism.runtime.override;

class Employee{
	int id;
	String name;
	double salary;
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public void work() {
		System.out.println(name+" is working.....");
	}
}

class Dev extends Employee{

	public Dev(int id, String name, double salary) {
		super(id, name, salary);
	}
	
	@Override
	public void work() {
		System.out.println(name+" is developing.....");
	}
	
}

class TestEngg extends Employee{

	public TestEngg(int id, String name, double salary) {
		super(id, name, salary);
	}
	
	@Override
	public void work() {
		System.out.println(name+" is testing.....");
	}
	
}

public class TestEmployee {
	public static void display(Employee e) {
		System.out.println("Name : "+e.name );
		System.out.println("ID : "+e.id );
		System.out.println("Salary : "+e.salary );
		e.work();
		System.out.println("------------------");
	}
	
	public static void main(String[] args) {
		Employee e1 = new Dev(1234,"Raja",78945.66);
		display(e1);
		Employee e2 = new TestEngg(5678,"Rani",68945.66);
		display(e2);
	}
}
