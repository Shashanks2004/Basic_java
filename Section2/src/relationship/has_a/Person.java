package relationship.has_a;

public class Person {
	String name;
	int age;
	char gender;
	String email;
	long phno;
	Passport pass;
	
	public Person(String name, int age, char gender, String email, long phno) {
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.email = email;
		this.phno = phno;
	}
	
	public void addPassportDetails(long passportnumber, String validity) {
		pass = new Passport(passportnumber, validity);
	}
	
}
