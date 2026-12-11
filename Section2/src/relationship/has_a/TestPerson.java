package relationship.has_a;

public class TestPerson {
	public static void main(String[] args) {
		Person per = new Person("Abhi",25,'m',"ABhi@gmail.com",7019885207l);
		System.out.println("Name : "+per.name );
		System.out.println("Age : "+per.age );
		System.out.println("Gender : "+per.gender );
		System.out.println("Email : "+per.email );
		System.out.println("Phno : "+per.phno);
		per.addPassportDetails( 701988520712345l,"31-12-2026");
		System.out.println("PassportNumber: "+per.pass.passportnumber );
		System.out.println("Validity : "+per.pass.validity );
	}
}
