package Thead;

public class threadCreate_mainMethod
{
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t1=new Thread()
		{
			public void run()
			{
				System.out.println("first thread"+Thread.currentThread().getName());
			}
		};
		Thread t2=new Thread()
		{
			public void run()
			{
				System.out.println("second thread"+Thread.currentThread().getName());
			}
		};
		
		t1.start();
		t2.start();
	}

}
