package multithreading;

import java.util.Random;

public class GenerateRandomNumber extends Thread {
	public void run() {
		int[] numbers=new int[10];
		Random r=new Random();
		for(int i=1;i<10;i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(r.nextInt());
		}
		//System.out.println(r.nextInt());
	}
 
}
