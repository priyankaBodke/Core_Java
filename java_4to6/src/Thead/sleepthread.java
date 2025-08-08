package Thead;


	
	class E extends Thread
	{
		int i;
		public void run()
		{
			for(i=1;i<=10;i++)
			System.out.println(i*2);
		}
		}
	class F extends Thread
	{
		int i;
		public void run()
		{
			for(i=1;i<=10;i++)
			System.out.println(i*3);
		}
		}
	public class sleepthread {


	

		public static void main(String[] args) {
			// TODO Auto-A method stub
			E ob=new E();
			F ob1=new F();
			try {
			ob.start();
			Thread.sleep(25000);
			
			}
			catch (Exception e)
			{
				System.out.print("exception");
			}
	      ob1.start();
		}

	}
