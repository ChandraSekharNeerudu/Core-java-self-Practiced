package sampl1;

	import java.io.*;

	import java.util.Scanner;

	//Main class
	class GFG {

	 // Main driver method
	 public static void main(String args[])
	 {

	     // Creating object of Scanner class to
	     // read input from keyboard
	     Scanner scn = new Scanner(System.in);      // scanner class cant use next line after next int // 
                                                         //bcz nextInt reads only integer value when we enter intiger value and clicks on the enter button creats a \n with//
	                                                        //integervalue like 20\n but nextInt reads only ineger value leaves the \n then when we use nextLine its work is to read the//
	                                                          // text up to \n but here already \n is there which is leaved by nextInt so,it will read \n and terminates thats why we cant//
	                                                           //able to enter the text so we will use again nextLine for reading the text//
	     System.out.println("Enter an integer");

	     // Using nextInt() to parse integer values
	     int a = scn.nextInt();
	     System.out.println("Enter a String");

	     // Using nextLine() to parse string values
	     String b = scn.nextLine();
	     String b1 = scn.nextLine();

	     // Display name and age entered above
	     System.out.printf("You have entered %d and name as %s ",a, b1);
	 }
	}


