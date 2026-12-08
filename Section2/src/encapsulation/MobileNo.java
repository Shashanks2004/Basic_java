package encapsulation;

public class MobileNo {
	private long phno;
	private String userName;
	
	public MobileNo() {
		
	}
	
	public void setPhno(long phno) {
		if(phno<=9999999999l) {
			this.phno = phno;
		}else{
			System.out.println("Invalid number");
		}
	}
	
	public long getPhno() {
		return phno;
	}
	
	public void setUserName(String userName) {
		if(userName==null && userName.isBlank()) {
			System.out.println("Name is blank");
		}else {
			this.userName=userName;
		}
	}
	public String getUserName() {
		return userName;
	}
}
