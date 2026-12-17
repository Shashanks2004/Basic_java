class GoogleMeet
{
	String link;
	int code;
	String time;
	
	GoogleMeet(){
		System.out.println("Meeting started");
	}
	
	GoogleMeet(String link){
		this.link=link;
		System.out.println("You can start meeting with link");
	}
	
	GoogleMeet(int code){
		this.code=code;
		System.out.println("You can start meeting with code");
	}
	
	GoogleMeet(String link, int code){
		this.link=link;
		this.code=code;
	}
	
	GoogleMeet(String link, int code, String time){
		this.link=link;
		this.code=code;
		this.time=time;
	}
	
	public void display(){
		System.out.println("link is :"+link);
		System.out.println("code is : "+code);
		System.out.println("time is : "+time);
	}
	
	public static void main(String[] args) 
	{
		GoogleMeet g1= new GoogleMeet();
		g1.display();
		GoogleMeet g2= new GoogleMeet("https://abcdef");
		g2.display();
		GoogleMeet g3= new GoogleMeet("https://abcdef",1124);
		g3.display();
		GoogleMeet g4= new GoogleMeet("https://abcdef",12345,"15 mins");
		g4.display();
	}
}
