package practice;

public class Example {
	synchronized public void nums(int n)
	{
		for(int i=1;i<=200;i++)
		{
			n+=i;
			System.out.println("num is:"+n);
			try {
	              Thread.sleep(1000);
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
	}
	public static void main(String[] args) {
		Example o=new Example();
		Thread t1=new Thread(){
			public void run()
			{
				o.nums(2);
				try {
					sleep(1000);
				}
				catch(Exception e)
				{
					System.out.println(e);
				}
			}
			
		};
		
		Thread t2=new Thread(){
			public void run()
			{
				o.nums(3);
				try {
					sleep(1000);
				}
				catch(Exception e)
				{
					System.out.println(e);
				}
			}
			
		};
		t1.start();
		t2.start();
	}

}
