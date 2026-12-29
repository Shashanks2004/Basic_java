package Collections.Set.TreeSet;

import java.util.Comparator;
import java.util.TreeSet;

class Account{
	Integer id;
	String name;
	Double balance;
	
	public Account(Integer id, String name, Double balance) {
		this.id = id;
		this.name = name;
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", balance=" + balance ;
	}
	
}

class AccountSort implements Comparator<Account>{

	@Override
	public int compare(Account o1, Account o2) {
		return o1.balance.compareTo(o2.balance);
	}
	
}

public class TreeAccount {
	public static void main(String[] args) {
		Comparator<Account> c = new AccountSort();
		TreeSet<Account> t = new TreeSet(c);
		t.add(new Account(112,"Sam",79855.9));
		t.add(new Account(127,"Rober",45699.2));
		t.add(new Account(112,"Pooran",35489.69));
		t.add(new Account(112,"Albert",149000.23));
		
		for(Account m : t) {
			System.out.println(m);
		}
	}
}

