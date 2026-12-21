package ObjectClass;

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

	@Override
	public String toString() {
		return "Id : " + id+", Name : "+name+", salary : "+salary+"\n";  
	}
	
	@Override
	public boolean equals(Object o) {
		Employee a = (Employee)o;
		return this.id==a.id;
	}
	
	@Override
	public int hashCode() {
		return id;
	}
	
}

public class WithHashcode {
	public static void main(String[] args) {
		Employee e1 = new Employee(123,"scott",4589.69);
		Employee e2 = new Employee(123,"Abhi",5569.96);
		Employee e3 = new Employee(456,"Smith",7798.23);
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);
		System.out.println(e1.equals(e2));
		System.out.println(e1.equals(e3));
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());
		System.out.println(e3.hashCode());
		
	}
}
