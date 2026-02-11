package Collections;

import java.util.Enumeration;
import java.util.Hashtable;

public class itrations {
	public static void main(String[] args) {
		
		Hashtable<Integer, String> ht=new Hashtable<Integer, String>();
		ht.put(12, "pandu");
		ht.put(14, "chandu");
		ht.put(16, "goutham");
		
		Enumeration<String> e  =ht.elements();
		while(e.hasMoreElements())
		{
			System.out.println(e.nextElement());
		}
	}

}
