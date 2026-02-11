package Collections;

import java.util.*;

public class Vect {
	public static void main(String[] args) {
		Vector<Integer> v1=new Vector<>();
		// ADDITION //
		v1.add(1);
		//v1.add("hii");
		v1.add(2);
		System.out.println(v1);
		
		Vector v2=new Vector();
		v2.add("A");
		v2.add("B");
		v2.add("C");
		v2.add(0, "D");
		System.out.println(v2);
		
		//v1.addAll(v2);
		//System.out.println(v1);
		v1.addAll(0,v2);
		System.out.println(v1);
		Object[] arr=v1.toArray();
		System.out.println(Arrays.toString(arr));
		
		//  SIZE() and CAPACITY()   //
		
		System.out.println(v1.size());
		System.out.println(v1.capacity());
		
		//       GET       //
		
		System.out.println(v2.get(2));
		System.out.println(v2.getFirst());
		System.out.println(v2.getLast());
		
		//      VERIFICATION     //
		
		System.out.println(v1.contains("B"));
		System.out.println(v1.containsAll(v2));
		
		//      DELETION        //
		
		v1.remove(0);
		System.out.println(v1);
		v1.remove("C");
		System.out.println(v1);
		v1.removeAll(v2);
		System.out.println(v1);
		
		//      UPDATION        //
		
		v1.set(1, 3);
		System.out.println(v1);
		
		//   OTHER METHODS      //
		  
		System.out.println(v1.indexOf(3));
		System.out.println(v1.lastIndexOf(3));
		
		Object[] a=v1.toArray();
		System.out.println(a[0]);
		
		v1.clear();
		System.out.println(v1);
		
		
	
		
	}

}
