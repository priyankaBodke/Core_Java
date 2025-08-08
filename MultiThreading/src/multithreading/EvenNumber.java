package multithreading;

public class EvenNumber extends Thread{
  public void run() {
	for(int i=1;i<=20;i++) {
		if(i%2==0) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i);
			
		}
	}
  }	
	

}
