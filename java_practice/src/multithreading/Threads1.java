package multithreading;
import java.lang.*;

//By extending  Thread class//
class  Threads2 extends Thread{
	
	public void run()
	{
		for(int i=0;i<100;i++)
		{
		System.out.println("By extending  Thread class");
		}
	}
}
//By implementing Runnable Interface //
	class Threads3 implements Runnable
	{
		@Override
		public void run()
		{
			for(int i=0;i<100;i++)
			{
			System.out.println("thread by using Runnable interface");
			}
		}
	}
	

public class Threads1 {
	public static void main(String[] args)throws InterruptedException {
		Threads2 t1=new Threads2();
		t1.start();
		t1.sleep(1000);
		Threads3 t2=new Threads3();
		Thread t3=new Thread(t2);
		t3.setPriority(10);
		t3.start();
		t1.setName("firstthread");
		System.out.println(t1.threadId()+"   "+t1.getName()+"    "+t1.getPriority());
		System.out.println(t3.threadId()+"   "+t3.getName()+"    "+t3.getPriority());
		
		
		
		
	}
	
}

