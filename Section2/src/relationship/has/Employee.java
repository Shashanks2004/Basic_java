package relationship.has;

public class Employee {
	String ename;
	int eid;
	double salary;
	String role;
	Department dept;
	public Employee(String ename, int eid, double salary, String role, String dname, int id, String manager) {
		this.ename = ename;
		this.eid = eid;
		this.salary = salary;
		this.role = role;
		dept=new Department( dname, id,  manager);
	}
	
	
}
