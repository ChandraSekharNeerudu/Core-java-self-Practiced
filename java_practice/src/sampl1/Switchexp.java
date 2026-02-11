package sampl1;

import java.util.Scanner;

public class Switchexp {
	public static void main(String[] args) {
		Scanner scann=new Scanner(System.in);
		System.out.println("enter a number");
		int n=scann.nextInt();
		String result="";
		
		result=switch(Integer.compare(n, 0)) {
		
		case -1 -> "negetive";
		case 0 -> "zero";
		case 1 -> {
			if(n%2==0)
				yield "positve & even";
			else
      			yield "positive &  odd";	
		}
		default -> throw new IllegalArgumentException("Unexpected value: " + Integer.compare(n, 0));// aouto matically added
		};
		System.out.printf("given number %d is %s",n, result );
		
	}

}
