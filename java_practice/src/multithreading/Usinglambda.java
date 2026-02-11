package multithreading;

public class Usinglambda {
	public static void main(String[] args)  {
		Runnable r1=() -> 
		{
			for(int i=0;i<100;i++)
			{
			System.out.println("By extending  Thread class");
			}
		};
		
		Runnable r2=() ->
		{
			for(int i=0;i<100;i++)
			{
			System.out.println("thread by using unnable interface");
			}
		};
		
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r2);
		t1.start();
		t2.start();

		
	}

}
