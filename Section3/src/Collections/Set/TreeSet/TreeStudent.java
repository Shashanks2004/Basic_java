package Collections.Set.TreeSet;

import java.util.*;

class Student{
	Integer id;
	String name;
	String course;
	
	public Student(Integer id, String name, String course) {
		super();
		this.id = id;
		this.name = name;
		this.course = course;
	}

	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", course=" + course ;
	}
	
}

class StudentSort implements Comparator<Student>{

	@Override
	public int compare(Student o1, Student o2) {
		return o1.name.compareTo(o2.name);
	}
	
}

public class TreeStudent {
	public static void main(String[] args) {
		Comparator<Student> c = new StudentSort();
		TreeSet<Student> t = new TreeSet(c);
		t.add(new Student(112,"Abhi","JFS"));
		t.add(new Student(127,"salem","JFS"));
		t.add(new Student(112,"Kabir","JFS"));
		t.add(new Student(112,"Arjun","JFS"));
		
		for(Student s : t) {
			System.out.println(s\);
		}
	}
}
