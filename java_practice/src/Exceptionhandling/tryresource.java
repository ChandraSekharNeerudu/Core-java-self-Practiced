package Exceptionhandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class tryresource {
	public static void main(String[] args) throws NumberFormatException, IOException {
		int num=0;
		System.out.println("enter a number:");
		
		try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in)))  // BY USING THIG THIS WE DONT NEED TO CLOSE BUFFERED READER EXPLICITLY //
		
		{
			
			num=Integer.parseInt(br.readLine());
			System.out.println(num);
			
		}
		finally
		{
			System.out.println("hello");
		}
	}

}
