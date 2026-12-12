package relationship.is_a.single;

public class TestEnggApp {
	public static void main(String[] args) {
		TestEng t = new TestEng(175, 75000, "hr", "Abhi", 75);
		System.out.println("Name : "+t.name);
		System.out.println("Name : "+t.id);
		System.out.println("Name : "+t.role);
		System.out.println("Name : "+t.salary);
		System.out.println("Name : "+t.noOfBugs);
	}
}
