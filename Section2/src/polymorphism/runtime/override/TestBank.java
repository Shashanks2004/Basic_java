package polymorphism.runtime.override;

class Bank{
	String name, managerName, ifsc, branch;

	public Bank(String name, String managerName, String ifsc, String branch) {
		super();
		this.name = name;
		this.managerName = managerName;
		this.ifsc = ifsc;
		this.branch = branch;
	}
	
	public void rateOfintrest() {
		System.out.println("rate of intrest is : 5%");
	}
	
}

class SBI extends Bank{

	public SBI(String name, String managerName, String ifsc, String branch) {
		super(name, managerName, ifsc, branch);
	}
	
	public void rateOfintrest() {
		System.out.println("rate of intrest is : 6.5%");
	}
	
}

class ICICI extends Bank{

	public ICICI(String name, String managerName, String ifsc, String branch) {
		super(name, managerName, ifsc, branch);
	}
	
	public void rateOfintrest() {
		System.out.println("rate of intrest is : 7%");
	}
	
}

public class TestBank {
	public static void display(Bank b) {
		System.out.println("Name : "+b.name);
		System.out.println("Manager Name : "+b.managerName);
		System.out.println("IFSC : "+b.ifsc);
		System.out.println("Branch : "+b.branch);
		b.rateOfintrest();
		System.out.println("-----------------");
	}
	
	public static void main(String[] args) {
		Bank b1= new SBI("Adil","Abdul","SBI006","Shivajinagar");
		display(b1);
		Bank b2= new ICICI("Ajay","Kanaka","ICICI025","MG road");
		display(b2);
	}
}
