package Files;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class Outputstream {
	public static void main(String[] args) throws IOException  {
		
		//FileOutputStream
		
		 File f1=new File(".\\sample1.txt");
		 if(!f1.exists())
			  System.out.println(f1.createNewFile());
		 
		 String s="hii how are you\n"+"what are you doing";
		 FileOutputStream fo=new  FileOutputStream(f1);
		 
		 for(char c:s.toCharArray())
		 {
			 fo.write((int)c);
		 }

		 fo.flush();
		 
		 
		 
		 File f2=new File(".\\sample2.txt");
		 if(!f2.exists())
			  System.out.println(f2.createNewFile());
		 
		 FileWriter fw=new FileWriter(f2);
		 String S2=("what is happening\n"+"all are ok");
		 
		 fw.write(S2);
		 fw.flush();
		 
		 
		 File f3=new File(".\\sample3.txt");
		 if(!f3.exists())
			  System.out.println(f3.createNewFile());
		 
		 FileWriter fw2=new FileWriter(f3);
		 
		 BufferedWriter bw = new BufferedWriter(fw2);
		 
		 String S3=(" what are your plans today"+"\nare you guys travelling to any place");
		 
		 bw.write(S3);
		 bw.flush();
		 
		 
		 
		 
		 
		 
	}

}
