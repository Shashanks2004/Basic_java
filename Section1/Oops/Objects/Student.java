class Student 
{
	int id, age;
	String name, email, course;
	public static void main(String[] args) 
	{
		Student s1 =new Student();
		s1.id=15;
		s1.name="ABC";
		s1.age=22;
		s1.email="abc@gmail.com";
		s1.course="Java Full stack";
		System.out.println("id is : "+s1.id);
		System.out.println("name is : "+s1.name);
		System.out.println("age is : "+s1.age);
		System.out.println("email is : "+s1.email);
		System.out.println("course is : "+s1.course);
		Student s2 =new Student();
		s2.id=17;
		s2.name="DEF";
		s2.age=22;
		s2.email="def@gma  il.com";
		s2.course="Python Full stack";
		System.out.println("id is : "+s2.id);
		System.out.println("name is : "+s2.name);
		System.out.println("age is : "+s2.age);
		System.out.println("email is : "+s2.email);
		System.out.println("course is : "+s2.course);
	}
}
