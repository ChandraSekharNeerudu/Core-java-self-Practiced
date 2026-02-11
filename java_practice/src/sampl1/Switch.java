package sampl1;

import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
	    System.out.println("enter any number");
	    int num=scanner.nextInt();
	    int a=num%2;
	    switch(a)
	    {
	    case 0:
	    	System.out.println("even number");
	        break;
	    case 1:
	    	System.out.println("odd number");
	    break;
	    default:
	    	System.out.println("invalid input");
	    	break;
	    }
	}

}
