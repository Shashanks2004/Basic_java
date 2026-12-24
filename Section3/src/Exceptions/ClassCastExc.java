package Exceptions;

public class ClassCastExc {
	public static void main(String[] args) {
		try {
			Object o = new Object();
			ClassCastExc c = (ClassCastExc)o;
		}catch(ClassCastException e){
			System.out.println(e.getMessage());
		}
	}
}
