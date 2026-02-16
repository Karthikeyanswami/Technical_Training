package Day_3_Java;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class ThreadEx {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		System.out.println("---USING CALLABLE----");
		Numbers num = new Numbers();
		Numbers num1 = new Numbers();
		ExecutorService service = Executors.newSingleThreadExecutor();
		Future <Integer> future = service.submit(num);
		Future <Integer> future1 = service.submit(num1);
		System.out.println("START");
		System.out.println("sum = "+future.get());
		System.out.println("sum = "+future1.get());
		service.shutdown();
		
		System.out.println("---USING RUNNABLE----");
		Numbers_1 n = new Numbers_1();
		Numbers_1 n1 = new Numbers_1();
		
		Thread t1 = new Thread(n);
		Thread t2 = new Thread(n1);
		
		t1.start();
		t2.start();
		
		System.out.println("---FUTURE TASK----");
		FutureTask<Integer> r1 = new FutureTask<Integer>(num);
		FutureTask<Integer> r2 = new FutureTask<Integer>(num1);
		
		ExecutorService service1 = Executors.newFixedThreadPool(10);
		service1.execute(r1);
		service1.execute(r2);
		
		while(true) {
			if (r1.isDone())
				System.out.println("Task 1 op ="+r1.get());
			if (r2.isDone())
				System.out.println("Task 2 op ="+r2.get());
			
			if(r1.isDone() && r2.isDone()) {
				System.out.println("Both done");
				service.shutdown();
				return;
				
			}
				
		}
		
		

	}

}
