package sampl1;

import java.util.Scanner;

public class Evenodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
    System.out.println("enter any number");
    int num=scanner.nextInt();
    if (num%2==0)
    {
    	System.out.println("number "+num+" is even");
    }
    else
    {
    	System.out.println("number "+num+" is odd");
    }
	}

}
