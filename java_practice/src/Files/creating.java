package Files;

import java.io.File;
import java.io.IOException;

public class creating {
	public static void main(String[] args) throws IOException {
		
		  File f=new File("D:\\sample.txt"); 
			
			  if(f.exists())
				  System.out.println(f.delete());
			  System.out.println(f.createNewFile());
			 
		 
	  System.out.println(f.isHidden());
	 // System.out.println(f.canWrite());
	  System.out.println(f.setWritable(true));
	  //f.delete();
	}
	

}
