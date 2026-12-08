package encapsulation;

public class MainStudent {
	public static void main(String[] args) {
		Student s = new Student();
		s.setName("Abijeet");
		s.setAge(11);
		s.setUsn("1Ah22cs151");
		s.setMarks(99);
		s.display();
		System.out.println(s.getMarks());
	}
}
