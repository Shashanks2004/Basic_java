package relationship.is_a.single;

public class TestEng extends Employee {
	int noOfBugs;

	public TestEng(int id, double salary, String role, String name, int noOfBugs) {
		super(id, salary, role, name);
		this.noOfBugs = noOfBugs;
	}
}
