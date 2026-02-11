package Exceptionhandling;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Exception {

	public static void main(String[] args)throws IOException {
		
	
	
	int a=10;
	int b=0;
	int c;
	
	try(BufferedReader br=new BufferedReader(new InputStreamReader(System.in)))// used close bufferreader automatically //
	{
		int x=a/b;
		c=Integer.parseInt(br.readLine());
		 
	 
	}
	
	catch( ArithmeticException e) {
		System.out.println(e);
		System.out.println(e.getMessage());//reason for exception
		//System.out.println(Arrays.toString(e.getStackTrace()));
		e.printStackTrace();
		throw e;//exception handling gives back to java so,execution is stopped
		//System.out.println("unreachable code");
	}
	
	/*
	 * finally {
	 * System.out.println("excecuted with out considering exception present or not"
	 * ); }
	 */

	System.out.println("end of program");
	
	}

}
