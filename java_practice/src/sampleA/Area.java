package sampleA;

import java.util.Scanner;

public class Area {
	public static int a;
    public  static int b;
    public  static  int  c;
      Area( double x,double y,double z)
    {
    	a= (int )x;
    	b= (int) y;
    	c= (int) z;
    }
      public int volume() {
    	  return a*b*c;
    	  
      }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Scanner scanner =new Scanner(System.in); System.out.println("enter hieght");
		 * a=scanner.nextInt(); System.out.println("enter width"); b=scanner.nextInt();
		 * System.out.println("enter length"); c=scanner.nextInt();
		 */
           
           Area obj=new Area(6.6,8.8,9.6);
           
           System.out.println(obj.volume());
           
           
	}

}
