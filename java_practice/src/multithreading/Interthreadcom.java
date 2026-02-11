package multithreading;

class A
{
int num;
boolean valueset=false;// No value is there //
public  void put(int num) throws InterruptedException
{
	while(valueset)
	{
		wait();
	}
	
	System.out.println("put:"+num);
	this.num=num;
	valueset=true;
	notify();
}
public  void get()throws InterruptedException
{
	while(!valueset)
	{
		wait();
	}
	
	System.out.println("get:"+num);
	valueset=false;
	notify();
}
}
class Producer implements Runnable{
	
	A a=new A();
	public void run()
	{
		int i=0;
		while(true)
		{try {
			a.put(i++);
			Thread.sleep(1000);} catch(Exception e) {}
		}
	}
	
}
class Consumer  implements Runnable{
	
	A a=new A();
	public void run()
	{
		while(true)
		{	try {
			a.get();
		Thread.sleep(1000);} catch(Exception e) {}
		}
	}
	
}
public class Interthreadcom {
	public static void main(String[] args) {
		Runnable r1=new Producer(); 
		Thread t1=new Thread(r1);
		t1.start();
		
		Runnable r2=new Consumer(); 
		Thread t2=new Thread(r2);
		t2.start();
	}

}
