package Files;

import java.io.File;
import java.io.IOException;

public class Relativepath {
	public static void main(String[] args) throws IOException {
		
		File f=new File(".\\sample.txt");
		
		 if(f.exists())
			  System.out.println(f.delete());
		  System.out.println(f.createNewFile());
		 
			/*
			 * File f1=new File(".\\sample3.txt");
			 * 
			 * if(f1.exists()) System.out.println(f1.delete());
			 * System.out.println(f1.createNewFile());
			 * 
			 * f1.delete();
			 */
			 
	}

}
