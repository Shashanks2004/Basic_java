package Collections.Iterator;

import java.util.ArrayList;
import java.util.ListIterator;

class Employee{
	Integer id;
	String name;
	Double salary;
	
	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", salary=" + salary ;
	}

	public Employee(Integer id, String name, Double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
}

public class EmployeeType {
	public static void main(String[] args) {
		ArrayList<Employee> a = new ArrayList();
		a.add(new Employee(151,"ABCD",45699.61));
		a.add(new Employee(151,"ABCD",45699.61));
		a.add(new Employee(151,"ABCD",45699.61));
		ListIterator i = a.listIterator(a.size());
		for(Employee emp : a) {
			System.out.println(emp); 
		}
	}
}
