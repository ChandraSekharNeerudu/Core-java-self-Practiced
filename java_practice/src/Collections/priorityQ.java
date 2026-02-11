package Collections;

import java.util.PriorityQueue;

public class priorityQ {
	
	public static void main(String[] args) {
		
		PriorityQueue<Integer> pq1=new PriorityQueue<>();
		
		pq1.add(4);
		pq1.add(5);
		pq1.add(6);
		pq1.offer(2);
		pq1.offer(1);
		
		/*
		 * high priority elment added to the the head remaining are added in 
		 * random wayfor integers default priority
		 *  is least ele had high priority
		 */
		System.out.println(pq1);
		System.out.println(pq1.peek());
		
		System.out.println(pq1.poll());
		System.out.println(pq1);
		
		
		
		
		
		for(int i: pq1)//dont use
		{
			System.out.println((i));
		}
		System.out.println();
		while(!pq1.isEmpty())
		{
			System.out.println(pq1.poll());
		}
		
		pq1.clear();
		}

}
