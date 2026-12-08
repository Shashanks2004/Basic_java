package encapsulation;

public class MainEmployee {
	public static void main(String[] args) {
		Employee e = new Employee(123,"Abhi");
		System.out.println(e.id);
		System.out.println(e.name);
		System.out.println(e.getSalary());
		e.setSalary(54321);
		System.out.println(e.getSalary());
	}
}
