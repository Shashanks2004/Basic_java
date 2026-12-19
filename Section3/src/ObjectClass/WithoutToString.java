package ObjectClass;

class Book{
	String name;
	int pages;
	double amount;
	
	Book(String name,int pages,double amount){
		this.name=name;
		this.pages=pages;
		this.amount=amount;
	}
	
}

public class WithoutToString {
	public static void main(String[] args) {
		Book b1 = new Book("Java",100,1000);
		Book b2 = new Book("Python",200,1000);
		System.out.println(b1);
		System.out.println(b2);
	}
}
