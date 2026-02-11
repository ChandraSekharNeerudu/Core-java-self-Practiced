package Files;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class Inputstream{
 public static void main(String[] args) throws IOException {
	 
	 File f1=new File(".\\sample1.txt");
	 if(!f1.exists())
		  System.out.println(f1.createNewFile());
	 
	 
	 FileInputStream fs=new FileInputStream(f1);
	 
	 
	 int Ascii;
	 
	 
		
		  while ((Ascii=fs.read())!=-1) {
			  System.out.print((char)Ascii);
			  }
		 
	 fs.close();
	 System.out.println();
	 
	 
	 //Scanner
	 File f2=new File(".\\sample2.txt");
	 if(!f2.exists())
		  System.out.println(f2.createNewFile());
	 
	 Scanner sc=new Scanner(f2);
	   while(sc.hasNextLine())
	   {
		   System.out.println(sc.nextLine());
	   }
	   sc.close();
	   
	   
	   //FileReader
	   
	   File f3=new File(".\\sample3.txt");
	   if(!f3.exists())
			  System.out.println(f3.createNewFile());
	   FileReader fr=new FileReader(f3);
	   
	   int Asc=0;
	   
	  while((Asc= fr.read())!=-1)
	  {
		  System.out.print((char)Asc);
	  }
	  System.out.println();
	     fr.close();
	  
	  //Bufferedreader 
	  FileReader fr2=new FileReader(f3);
		
		  BufferedReader br=new BufferedReader(fr2); 
		  String S="";
		  while((S=br.readLine())!=null) 
		  { 
			  System.out.println(S);
			  
		  }
		  fr.close();
		  
		  br.close();
		  
		 
	 
}

}
