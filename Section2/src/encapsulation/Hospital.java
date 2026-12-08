package encapsulation;

public class Hospital {
	private String name;
	private int age;
	private int patientID;
	private long phNo;
	
	public void setAge(int age) {
		if(age<0 || age>125) {
			System.out.println("Age is invalid");
		}else {
		    this.age = age;
		}
	}
	
	public void setName(String name) {
		if(name==null && name.isBlank()) {
			System.out.println("Name is blank");
		}else {
			this.name=name;
		}
	}
	
	public void setPatientID(int patientID) {
		this.patientID = patientID;
	}
	
	public void setPhNo(long phNo) {
		if(phNo<=9999999999l) {
			this.phNo = phNo;
		}else {
			System.out.println("Invalid number");
		}
	}
	
	public void display() {
		System.out.println("Name is : "+name);
		System.out.println("Age is : "+age);
		System.out.println("Patient iD is : "+patientID);
		System.out.println("Phone Number is : "+phNo);
	}
}
