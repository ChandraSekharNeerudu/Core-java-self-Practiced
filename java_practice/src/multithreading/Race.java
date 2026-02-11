package multithreading;

public class Race {
	public static void main(String[] args) throws InterruptedException {
		Track tc=new Track();
		Runnable r1=() -> {			
			for(int i=0; i<2000;i+=20)
			{
				tc.counts();
			}
		};
		Runnable r2=() -> {		
			for(int i=0; i<2000;i+=20)
			{
				tc.counts();
			}
		};                                 
		Runnable r3=() -> {
			for(int i=0; i<2000;i+=20)
			{
				tc.counts();
			}
		};
		Runnable r4=() -> {
			for(int i=0; i<2000;i+=20)
			{
				tc.counts();
			}
		};
		Runnable r5=() -> {
			for(int i=0; i<2000;i+=20)
			{
				tc.counts();
			}
		};
		
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r2);
		Thread t3=new Thread(r3);
		Thread t4=new Thread(r4);
		Thread t5=new Thread(r5);
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		
		
		  t1.join();
		  t2.join();
		  t3.join();  //   JOIN IS USED TO STOP THE EXECUTION OF (PSVM) MAIN THREAD IF IT IS NOT USED SYSOUT TC,COUNT WILLBE PRINTED 
		  t4.join();                 // BEFORE ALL 5 THREADS GET COMPLEATS ITS EXCECUTION //
		  t5.join();
		 
		System.out.println(tc.count);
	}

}

class Track{
	int count=0;
	public synchronized void counts()         // Synchronized //
	{
		count+=20;
	}
}
