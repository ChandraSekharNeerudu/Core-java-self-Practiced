package leet;

import java.lang.invoke.StringConcatException;
import java.lang.Math;
import java.io.*;
import java.util.Scanner;

public class pract {
	  public static void main(String[] args) throws IOException {
	        Scanner sc=new Scanner(System.in);
			System.out.println("enter size of an arry");
			int n=sc.nextInt();
			int[]arr=new int[n];
			for(int i=0;i<arr.length;i++)
			{
				arr[i]=sc.nextInt();
			}
			
			int great=arr[0];
			int a=0;
			for(int i=1;i<n;i++)
			{
				
				if(great>arr[i])
				{
				great=great;
				}
				else
					great=arr[i];
				   a=i;
			}
			System.out.println("greater is:"+great);
			System.out.println("index is :"+(a-1));
}
}
