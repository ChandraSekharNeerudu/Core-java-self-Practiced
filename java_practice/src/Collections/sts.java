package Collections;

import java.util.*;

public class sts {
	public static void main(String[] args) {
		Set<Integer> t=new TreeSet<Integer>();
		Set<Integer> ls=new LinkedHashSet<>();
		Set<Integer> hs=new HashSet<>();
		t.add(2);
		t.add(5);
		t.add(1);
		t.add(8);
		t.add(3);
		System.out.println(t);//retrieval
	    ls.add(2);
		ls.add(5);
		ls.add(1);
		ls.add(8);
		ls.add(3);
		System.out.println(ls);
		hs.add(2);
		hs.add(5);
		hs.add(1);
		hs.add(8);
		hs.add(3);
		hs.add(10);
		hs.add(16);
		System.out.println(hs);
		
		hs.remove(5);
		System.out.println(hs);
		
		
		System.out.println(ls.contains(6));
		
		
		//tree operation
		
		
		
		
	}

}
