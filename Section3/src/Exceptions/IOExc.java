package Exceptions;

import java.io.File;
//import java.io.IOException;

public class IOExc {
	public static void main(String[] args)throws Exception {
		File f = new File("C:\\Users\\shashank\\OneDrive\\Desktop\\goutham\\example1.pdf");
		f.createNewFile();
		System.out.println("New File created");
	}
}
