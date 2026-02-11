package sampl1;

import java.security.PublicKey;
import java.util.Scanner;

public class Decision {
	
		// TODO Auto-generated method stub
 public int age;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub1
	   // int age;
		Decision obj=new Decision();
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter your age ");
		obj.age=scanner.nextInt();
		if(obj.age<18)
		{
			System.out.println("your are a minor");
		
		}
		else if (obj.age>=18) 
		{
			System.out.println("your are a major");
		}
	}

}
