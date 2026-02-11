package leet;

import java.util.Scanner;

public class Twosum {
	public  int n;
	public int target;
	//public int i[]=new int[n];
	public static void main(String[] args) throws ArrayIndexOutOfBoundsException {
		Twosum obj=new Twosum();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter no of elements in array:");
	 	obj.n=sc.nextInt();
	 	System.out.println(obj.n);
	 	 int i[]=new int[obj.n];
	     for(int j=0;j<i.length;j++)
	     {
			System.out.println("enter array values of index "+j );
			 i[j]=sc.nextInt();
	     }
	     for(int j=0;j<i.length;j++)
	     {
	    	 System.out.print(i[j]+ " ");
	     }
	     System.out.println();
	     System.out.println("enter target value:");
	     obj.target=sc.nextInt();
	     System.out.println(obj.target);
	     
	     int a;
	     int b;
	     for(a=0;a<i.length;a++)
	     {
	    	 for(b=a+1;b<i.length;b++)
	    	 {
	    		if(i[a]+i[b]==obj.target)
	    		{
	    		System.out.println(a+" "+b);
	    		}
	    	 }
	    	
	    
	     }
	     
	     
	
}
}
