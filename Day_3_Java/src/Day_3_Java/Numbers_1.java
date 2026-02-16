package Day_3_Java;

public class Numbers_1 implements Runnable {

	@Override
	public synchronized void run() {
		for (int i=0;i<3;i++)
			System.out.print(i+ " ");
		
		
	}

}
