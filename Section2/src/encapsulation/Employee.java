package encapsulation;

public class Employee {
	public int id;
	public String name;
	private double salary ;
	
	public Employee(int id,String name) {
		this.id=id;
		this.name=name;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public void setSalary(double salary) {
		if(salary > this.salary) {
			this.salary = salary;
		}else {
			System.out.println("Invalid salary ");
		}
	}
	
}
