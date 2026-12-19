package ObjectClass;

class Book123{
	String name;
	int pages;
	double amount;
	
	Book123(String name,int pages,double amount){
		this.name=name;
		this.pages=pages;
		this.amount=amount;
	}
	
	public String toString() {
		return "Name : "+ name +" "+"Pages : "+ name +" "+"Amount : "+ name  +"\n";
	}
	
}

public class WithToString {
	public static void main(String[] args) {
		Book123 b1 = new Book123("Java",100,1000);
		Book123 b2 = new Book123("Python",200,1000);
		System.out.println(b1);
		System.out.println(b2);
	}
}
