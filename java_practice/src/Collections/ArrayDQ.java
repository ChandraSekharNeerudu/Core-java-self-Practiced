package Collections;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

public class ArrayDQ {
	public static void main(String[] args) {
		
		ArrayDeque<String> ad=new ArrayDeque<String>();
		ad.add("ban");
		ad.addFirst("an");
		ad.addLast("can");
		ad.offer("dan");
		ad.offerFirst("Aa");
		ad.offerLast("en");
		System.out.println(ad);
		
		/*
		 * Collections.sort(ad, new Comparator<String>() {
		 * 
		 * @Override public int compare(String s1,String s2) { return s1.length() -
		 * s2.length(); }
		 * 
		 * }); System.out.println(ad);
		 */
		System.out.println(ad.peek());
		System.out.println(ad.peekFirst());
		System.out.println(ad.peekLast());
		System.out.println(ad.peek());
		
		System.out.println(ad.poll());
		System.out.println(ad);
		
		System.out.println(ad.pollFirst());
		System.out.println(ad);
		
		System.out.println(ad.pollLast());
		System.out.println(ad);
		
		System.out.println(ad.remove());
		System.out.println(ad);
		
		
		LinkedList<Integer> ll=new LinkedList<Integer>();
		//same as arradeque
	}

}
