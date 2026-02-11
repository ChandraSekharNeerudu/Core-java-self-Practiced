package sampleA;

import java.io.File;
import java.io.IOException;

public class HandlingFiles {

	public static void main(String[] args)  throws IOException {
		
		File f= new File("./sample.txt");
		/*
		 * if(f.exists()) System.out.println(f.delete());
		 * System.out.println(f.mkdirs());
		 */
		//f.delete();
		
		  if(f.exists()) System.out.println(f.delete());
		  System.out.println(f.createNewFile());
		  f.setWritable(true);
		  System.out.println(f.canWrite()); 
		  f.delete();
	}

}
