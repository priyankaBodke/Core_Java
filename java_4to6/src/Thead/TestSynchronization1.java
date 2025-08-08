package Thead;


	class table
	{
		public synchronized  void  printTable(int n)
		{
			for(int i=1;i<=10;i++)
			{
				System.out.println(i*n);
				try {
					Thread.sleep(150);
					
				}catch(Exception e) {}
			}
		}
	}
	class MyThread extends Thread
	{
		table t;
		MyThread (table t)
		{
			this.t=t;
		}
		public void run()
		{
			t.printTable(2);
		}
	}
	class MyThread1 extends Thread
	{
		table t;
		MyThread1 (table t)
		{
			this.t=t;
		}
		public void run()
		{
			t.printTable(3);
		}
	}
	public class TestSynchronization1 
	{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		table ob=new table(); 
		MyThread ob1=new MyThread(ob);
		MyThread1 ob2=new MyThread1(ob);
		ob1.start();
		ob2.start();
	}

}
