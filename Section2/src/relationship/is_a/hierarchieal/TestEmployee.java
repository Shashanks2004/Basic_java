package relationship.is_a.hierarchieal;


class Employee{
	String name,role;
	int age;
	double salary;
	public Employee(String name, String role, int age, double salary) {
		super();
		this.name = name;
		this.role = role;
		this.age = age;
		this.salary = salary;
	}
	
	public void details() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Role : "+role);
		System.out.println("Salary : "+salary);
	}
}

class Developer extends Employee{
	int noOfModules;

	public Developer(String name, String role, int age, double salary, int noOfModules) {
		super(name, role, age, salary);
		this.noOfModules = noOfModules;
	}
	
	public void devDisplay() {
		details();
		System.out.println("No of Modules : "+noOfModules);
	}
	
}

class TestEngg extends Employee{
	int noOfBugs;

	public TestEngg(String name, String role, int age, double salary, int noOfBugs) {
		super(name, role, age, salary);
		this.noOfBugs = noOfBugs;
	}
	
	public void testDisplay() {
		details();
		System.out.println("No of Bugs : "+noOfBugs);
	}
	
}

public class TestEmployee {
	public static void main(String[] args) {
		Developer d = new Developer("Abhi","Developer",29,79655.69,19);
		TestEngg t = new TestEngg("Ajay","Test Engg",26,45699.69,56);
		d.devDisplay();
		System.out.println();
		t.testDisplay();
	}
}
