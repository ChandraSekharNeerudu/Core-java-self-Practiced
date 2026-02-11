
package sampleA;

import java.util.Scanner;

public class Arrrays {
	
	public static void main(String[] args) {
		
	 
		Scanner scanner = new Scanner(System.in);
		int i;
		int j;
		int arr1[][]=new int[3][3];
		int arr2[][]=new int[3][3];
		int arr3[][]=new int[3][3];
		
		/*int sum=0; int k=0;
		 
		
		  System.out.println("enter row size"); i = scanner.nextInt();
		  System.out.println("enter coloum size"); j = scanner.nextInt(); int arr[][] =
		  new int[i][j];
		 
		
		  arr[1][2]=10; for(int x[]:arr) { for(int y:x) { System.out.print(y+"  "); }
		  System.out.println(); }
		  
		  
		 */ // int arr[][]=new int[i][j];
		
		
		  for (int a=0;a<3;a++) 
		  { for(int b=0;b<3;b++)
		  {
			System.out.printf("enter array value of arr[%d][%d]",a,b );
		  arr1[a][b]=scanner.nextInt(); 
		  } 
		  } 
		  
		  
		  for (int a=0;a<3;a++) 
		  { for(int b=0;b<3;b++)
		  {
			System.out.printf("enter array value of arr[%d][%d]",a,b );
		  arr2[a][b]=scanner.nextInt(); 
		  } 
		  } 
		
		  /* 
		  
		  for(int x[]:arr1){
			  for(int y:x)
		  {
				  System.out.print(y+ "   "); 
				  sum +=y;
				  k++;
				  
		  }
		  System.out.println();
		  }
		  System.out.println(sum);
		  System.out.println(arr.length);
		  
		  
		 }*/
		  
		  for(i=0;i<3;i++)
		  {
			  for(j=0;j<3;j++)
			  {
				arr3[i][j]=arr1[i][j]+arr2[i][j];  
			  }
		  }
		  for(int x[]:arr3)
		  {
			  for(int y:x)
			  {
				  System.out.print(y+"  ");
			  }
			  System.out.println();
		  }
		  
}
}

		
		


