package Exceptionhandling;

public class Gcpractice {
			public void finalize() {
			System.out.println("hello");
		}
			public static void main(String[] args) {   // Related to garbage
				Gcpractice o1=new Gcpractice();       
				Gcpractice o2=new Gcpractice();
				Gcpractice o3=new Gcpractice();
				
				o1=null; //garbage
				o2=o3; //garbage
				new Gcpractice(); //garbage
				
				System.gc();//internally calls finalize mehod
				
				
			}

}
