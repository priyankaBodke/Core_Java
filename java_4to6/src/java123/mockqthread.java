package java123;
public class mockqthread implements Runnable
{
	public void run()
	{
		
	}
	int n;
	public void Th1(int n)
	{
		System.out.println("thread called:");
		for(int i=1;i<=10;i++)
		{  
			try
			{
				System.out.println(i*n);
				Thread.sleep(1500);}catch(Exception e) {}			
		}
	}
	public static void main(String[] args) {
		mockqthread ob=new mockqthread();
		Thread th=new Thread();
		ob.Th1(5);

	}

}
