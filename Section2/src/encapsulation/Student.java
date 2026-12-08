package encapsulation;

public class Student {
	private String name;
	private int age;
	private String usn;
	private int marks;
	
	public Student() {
	}
	
	public void setAge(int age) {
		if(age>=10 && age<=25) {
			this.age = age;
		}else{
			System.out.println(" Age is invalid");
		}
	}
	 
	public void setName(String name) {
		if(name!=null || name.isBlank()) {
			this.name = name;
		}else {
			System.out.println("Name is blank");
		}
	}
	
	public void setUsn(String usn) {
		if(usn!=null || usn.isBlank()) {
			this.usn = usn;
		}
	}
	
	public int getMarks() {
		return marks;
	}
	
	public void setMarks(int marks) {
		if(marks>0) {
			this.marks=marks;
		}else {
			System.out.println("Enter marks :");
		}
	}
	
	public void display() {
		System.out.println("Name is : "+name);
		System.out.println("Age is : "+age);
		System.out.println("USN is : "+usn);
	}
}
