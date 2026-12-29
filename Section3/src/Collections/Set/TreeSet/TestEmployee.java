package Collections.Set.TreeSet;

import java.util.*;

class Employee implements Comparable<Employee>{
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
	
	@Override
	public int compareTo(Employee o) {
		return this.id.compareTo(o.id);
	}
	
}

public class TestEmployee {
	public static void main(String[] args) {
		Set<Employee> t = new TreeSet<>();
		t.add(new Employee(112,"Abhi",12345.62));
		t.add(new Employee(127,"Salem",59899.21));
		t.add(new Employee(116,"Kabir",25699.12));
		t.add(new Employee(119,"Arjun",45699.12));
		
		for(Employee s : t) {
			System.out.println(s);
		}
	}
}
