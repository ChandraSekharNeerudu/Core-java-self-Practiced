package PropFiles;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class Prop {
	public static void main(String[] args) throws IOException {
		File f=new File("db.properties");
		if(!f.exists())
			f.createNewFile();
		System.out.println("already exist");
		Properties pro=new Properties();
		
		pro.setProperty("url", "localhost");
		pro.setProperty("username", "admin");
		pro.setProperty("password", "admin123");
		
		FileOutputStream fo=new FileOutputStream(f);
		pro.store(fo,"properties file" );// hear properties file is just a comment that appear at top of db.properties file //
		
		//reading
		FileInputStream fi=new FileInputStream(f);
	     pro.load(fi);
	     Set<String> keys=pro.stringPropertyNames();
	    //Set<String> keys=pro.keySet();
	     System.out.println(keys);
	     
	     
	    Collection<Object> val= pro.values();
	    System.out.println(val);
	  System.out.println(  pro.get("url")   );     
	  System.out.println(pro.getProperty("username"));
	  
	  for(Object k : pro.keySet())
	  {
		System.out.println(k+">>>>>>>>>>>>>>"+pro.getProperty((String)k)); 
	  }
		
	  pro.setProperty("url", "globalhost");
	  System.out.println();
	  
	  for(Object k : pro.keySet())
	  {
		System.out.println(k+">>>>>>>>>>>>>>"+pro.getProperty((String)k)); 
	  }
	  
	  pro.remove("password");
	  System.out.println();
	  
	  for(Object k : pro.keySet())
	  {
		System.out.println(k+">>>>>>>>>>>>>>"+pro.getProperty((String)k)); 
	  }
	  //all map methods also used 
	  pro.put("pssword", "admin123");
	  System.out.println();
	  
	  for(Object k : pro.keySet())
	  {
		System.out.println(k+">>>>>>>>>>>>>>"+pro.getProperty((String)k)); 
	  }
			
	}

}
