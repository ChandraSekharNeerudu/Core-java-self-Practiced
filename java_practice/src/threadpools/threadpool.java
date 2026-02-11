package threadpools;


import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class threadpool {
  public static void main(String[] args)throws InterruptedException {
	  int i=0;
	ThreadPoolExecutor executor=new ThreadPoolExecutor(2,4,10,TimeUnit.MINUTES,
			new ArrayBlockingQueue<>(2),new CustomThreadFactory(),new CustomRejectHandler() );
	   
	executor.allowCoreThreadTimeOut(true);//if it is true then only CustomRejectHandler:10 is used for
	                                      //discard threads which are ideal for 10 minutes ,if false no thread is discareded //
	for(i=0;i<7;i++) {// first i=4 run then i=6 run then i=7 //
		executor.submit(() -> {
			try {
			Thread.sleep(5000);
			}
			catch (Exception e) {
				// TODO: handle exception
			}
	 System.out.println("Task is processed by: "+Thread.currentThread().getName());
		});
	}
}
}
class CustomThreadFactory implements ThreadFactory{

	@Override
	public Thread newThread(Runnable r) {
		// TODO Auto-generated method stub
		Thread th=new Thread(r);
		th.setPriority(5);
		th.setDaemon(false);
		return th;
	}
	
}
class CustomRejectHandler implements RejectedExecutionHandler{

	@Override
	public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
		// TODO Auto-generated method stub
		System.out.println("Task Rejected :"+ r.toString());
	}
	
}
