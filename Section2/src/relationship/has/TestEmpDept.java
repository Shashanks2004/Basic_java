package relationship.has;

public class TestEmpDept {
	public static void main(String[] args) {
		Employee emp = new Employee("Abhi",1234,80000,"Sales_head","Sales",007,"Karthik");
		System.out.println("Emp name : "+emp.ename );
		System.out.println("Emp id : "+emp.eid );
		System.out.println("Emp salary : "+emp.salary );
		System.out.println("Emp role : "+emp.role );
		System.out.println("Dept : "+emp.dept.dname);
		System.out.println("Dept id : "+emp.dept.id );
		System.out.println("manager : "+emp.dept.manager );
	}
}
