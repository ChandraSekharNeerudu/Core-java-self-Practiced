package Collections;

import java.util.*;

public class ArrayLi {
	public static void main(String[] args) {
		ArrayList o1=new ArrayList();
		o1.add(1);
		o1.add(2);
		o1.add(3);
		System.out.println(o1);
		
		ArrayList o2=new ArrayList();
		o2.add(3);
		o2.add(4);
		o2.add(0,5);
		System.out.println(o2);
		
		o1.add(o2);
		System.out.println(o1);
		
		System.out.println(o1.contains(4));
	    System.out.println(o1.containsAll(o2));
	    
	    o2.set(1, 6);
	    System.out.println(o2);
	    
	    System.out.println(o1.get(2));
	    
	    o1.remove(1);
	    System.out.println(o1);
	    o1.remove(o2);
	    System.out.println(o1);
	    
	    o1.clear();
	    System.out.println(o1);
	   
		
	}

}
